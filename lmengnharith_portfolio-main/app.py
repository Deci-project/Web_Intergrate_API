import os
from datetime import datetime

import requests
from flask import Flask, render_template, request, redirect, url_for, session, flash


app = Flask(__name__)
app.secret_key = os.urandom(24)
@app.route('/')
def home():
    return render_template('index.html')
@app.route("/about")
def about():
    return render_template('about.html')
@app.route("/projectsGD")
def projectsGD():
    project_list = [
        {"name": "E-commerce Website", "tech": "Laravel, MySQL"},
        {"name": "Portfolio Website", "tech": "Flask, Bootstrap"},
        {"name": "POS System", "tech": "PHP, JavaScript"}
    ]
    return render_template('projectsGD.html')

@app.route("/projectsWD")
def projectsWD():
    return render_template('projectsWD.html')

# ===== CONTACT FORM & TELEGRAM =====
TELEGRAM_BOT_TOKEN = '7958784585:AAHvbNADWlBGqTPzpgdMi3z-aZL2iw89Jng'
TELEGRAM_CHAT_ID = '1800819849'
TELEGRAM_API_URL = f'https://api.telegram.org/bot{TELEGRAM_BOT_TOKEN}/sendMessage'

def send_to_telegram(name, email, message):
    """Send contact form submission to Telegram."""
    try:
        telegram_message = f"""
🔔 *NEW CONTACT FORM SUBMISSION* 🔔

*Name:* {name}
*Email:* {email}
*Message:*
{message[:1000]}

*Time:* {datetime.now().strftime('%Y-%m-%d %H:%M:%S')}

📧 *Reply to:* {email}
        """
        payload = {
            'chat_id': TELEGRAM_CHAT_ID,
            'text': telegram_message,
            'parse_mode': 'Markdown',
            'disable_web_page_preview': True
        }
        response = requests.post(TELEGRAM_API_URL, json=payload, timeout=10)
        return response.status_code == 200
    except Exception as e:
        print(f"Error sending Telegram message: {e}")
        return False

@app.route('/contact', methods=['GET', 'POST'])
def contact():
    if request.method == 'POST':
        name = request.form.get('name')
        email = request.form.get('email')
        message = request.form.get('message')

        if not all([name, email, message]):
            flash('All fields are required.', 'danger')
            return redirect(url_for('contact'))

        telegram_sent = send_to_telegram(name, email, message)

        # store data in session
        session['contact_data'] = {
            'name': name,
            'email': email,
            'message': message,
            'timestamp': datetime.now().isoformat(),
            'telegram_sent': telegram_sent
        }

        if telegram_sent:
            flash('Message sent successfully! You will receive a response soon.', 'success')
        else:
            flash('Message saved! (Telegram notification failed)', 'warning')

        return redirect(url_for('contact_result'))

    return render_template('contact.html')

@app.route('/contact/result')
def contact_result():
    contact_data = session.get('contact_data')
    if not contact_data:
        flash('No contact form data found.', 'warning')
        return redirect(url_for('contact'))

    return render_template('contact_result.html', contact_data=contact_data)

if __name__ == "__main__":
    app.run(host="0.0.0.0", port=int(os.environ.get("PORT", 10000)))