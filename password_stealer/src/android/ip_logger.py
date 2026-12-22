# src/ip_logger.py
import requests

def get_ip_info():
    try:
        r = requests.get("http://ip-api.com/json/").json()
        return r
    except Exception:
        return {
            "country": "Unknown",
            "isp": "Unknown"
        }
