<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>LuxuryStay - Hotel Reservation System</title>
    <center><h1>WELCOME TO ACCESS PAGE </h1></center>
    <style>
        body { font-family: 'Playfair Display', serif; margin: 0; padding: 0; background: #f5f5f5; }
        .header { background: linear-gradient(135deg, #1a237e, #283593); color: white; padding: 35px; text-align: center; }
        .container { max-width: 1200px; margin: 20px auto; padding: 20px; }
        .booking-widget { background: white; padding: 30px; border-radius: 15px; margin-bottom: 30px; box-shadow: 0 4px 12px rgba(0,0,0,0.1); }
        .date-inputs { display: flex; gap: 15px; flex-wrap: wrap; }
        .date-inputs input { padding: 12px; border: 1px solid #ddd; border-radius: 8px; flex: 1; }
        .search-btn { background: #1a237e; color: white; padding: 12px 30px; border: none; border-radius: 8px; cursor: pointer; }
        .room-card { background: white; padding: 30px; margin-bottom: 25px; border-radius: 15px; box-shadow: 0 4px 12px rgba(0,0,0,0.1); }
        .room-header { background: #1a237e; color: white; padding: 20px; border-radius: 10px; margin-bottom: 20px; }
        .amenities { display: flex; flex-wrap: wrap; gap: 10px; margin: 20px 0; }
        .amenity-tag { background: #e8eaf6; padding: 8px 16px; border-radius: 20px; font-size: 0.9em; }
        .room-price { font-size: 2em; color: #1a237e; font-weight: bold; }
        .reserve-btn { background: #1a237e; color: white; padding: 15px 30px; border: none; border-radius: 8px; cursor: pointer; font-size: 16px; }
    </style>
</head>
<body>
    <div class="header">
        <h1>🏨 LuxuryStay Hotels</h1>
        <p>Experience Unparalleled Comfort & Elegance</p>
    </div>
    <div class="container">
        <div class="booking-widget">
            <h3>Find Your Perfect Stay</h3>
            <div class="date-inputs">
                <input type="date" placeholder="Check-in Date">
                <input type="date" placeholder="Check-out Date">
                <input type="number" placeholder="Number of Guests">
                <input type="number" placeholder="Number of Rooms">
                <button class="search-btn">Search Availability</button>
            </div>
        </div>
        <h2>Available Rooms</h2>
        <div class="room-card">
            <div class="room-header">
                <h3>Deluxe Ocean Suite</h3>
            </div>
            <p>Indulge in our spacious deluxe suite featuring panoramic ocean views, a private balcony, and premium amenities for the ultimate relaxation experience.</p>
            <div class="amenities">
                <span class="amenity-tag">🌊 Ocean View</span>
                <span class="amenity-tag">🛏️ King Bed</span>
                <span class="amenity-tag">📺 4K Smart TV</span>
                <span class="amenity-tag">🚿 Rain Shower</span>
                <span class="amenity-tag">📶 High-Speed WiFi</span>
                <span class="amenity-tag">🍾 Mini Bar</span>
            </div>
            <div class="room-price">$349/night</div>
            <button class="reserve-btn">Reserve Now</button>
        </div>
        <div class="room-card">
            <div class="room-header">
                <h3>Executive Business Room</h3>
            </div>
            <p>Designed for the modern professional with a dedicated workspace, ergonomic chair, and business center access.</p>
            <div class="amenities">
                <span class="amenity-tag">💼 Executive Desk</span>
                <span class="amenity-tag">📱 Business Center</span>
                <span class="amenity-tag">☕ Premium Coffee</span>
                <span class="amenity-tag">🅿️ Valet Parking</span>
            </div>
            <div class="room-price">$229/night</div>
            <button class="reserve-btn">Reserve Now</button>
        </div>
    </div>
</body>
</html>
