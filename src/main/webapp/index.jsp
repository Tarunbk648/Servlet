<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <center><h1>WELCOME TO REAL ESTATE LANDING PAGE<h1></center>
    <style>
        body { font-family: 'Lato', sans-serif; margin: 0; padding: 0; background: #f5f5f5; }
        .header { background: linear-gradient(135deg, #2e7d32, #43a047); color: white; padding: 35px; text-align: center; }
        .container { max-width: 1200px; margin: 20px auto; padding: 20px; }
        .filter-bar { background: white; padding: 25px; border-radius: 12px; margin-bottom: 35px; display: flex; gap: 15px; flex-wrap: wrap; box-shadow: 0 4px 12px rgba(0,0,0,0.1); }
        .filter-bar select, .filter-bar input { padding: 12px; border: 1px solid #ddd; border-radius: 8px; }
        .property-grid { display: grid; grid-template-columns: repeat(auto-fit, minmax(350px, 1fr)); gap: 30px; }
        .property-card { background: white; border-radius: 15px; overflow: hidden; box-shadow: 0 4px 12px rgba(0,0,0,0.1); }
        .property-image { height: 240px; background: linear-gradient(135deg, #2e7d32, #81c784); display: flex; align-items: center; justify-content: center; font-size: 5em; }
        .property-details { padding: 25px; }
        .property-price { font-size: 2em; color: #2e7d32; font-weight: bold; }
        .property-address { color: #666; margin: 12px 0; font-size: 1.1em; }
        .property-specs { display: flex; gap: 25px; margin: 18px 0; color: #555; flex-wrap: wrap; }
        .spec-item { display: flex; align-items: center; gap: 8px; }
        .contact-btn { background: #2e7d32; color: white; padding: 14px 28px; border: none; border-radius: 8px; cursor: pointer; width: 100%; font-size: 16px; }
        .featured-badge { background: #ff9800; color: white; padding: 6px 16px; border-radius: 20px; position: absolute; margin: 15px; font-weight: bold; }
    </style>
</head>
<body>
    <div class="header">
        <h1>🏠 HomeFind Real Estate</h1>
        <p>Find Your Perfect Home</p>
    </div>
    <div class="container">
        <div class="filter-bar">
            <select style="flex: 1;">
                <option>All Locations</option>
                <option>Downtown</option>
                <option>Suburbs</option>
                <option>Waterfront</option>
            </select>
            <select style="flex: 1;">
                <option>Any Price</option>
                <option>$100k - $300k</option>
                <option>$300k - $500k</option>
                <option>$500k+</option>
            </select>
            <select style="flex: 1;">
                <option>Any Type</option>
                <option>House</option>
                <option>Apartment</option>
                <option>Condo</option>
                <option>Townhouse</option>
            </select>
            <input type="number" placeholder="Min Beds" style="flex: 1;">
            <input type="number" placeholder="Min Baths" style="flex: 1;">
            <button class="contact-btn" style="width: auto;">Search Properties</button>
        </div>
        <h2>Featured Properties</h2>
        <div class="property-grid">
            <div class="property-card">
                <div class="property-image">🏡</div>
                <div class="property-details">
                    <div class="property-price">$425,000</div>
                    <div class="property-address">123 Oak Street, Riverside District</div>
                    <div class="property-specs">
                        <span class="spec-item">🛏️ 3 Beds</span>
                        <span class="spec-item">🚿 2 Baths</span>
                        <span class="spec-item">📐 1,850 sqft</span>
                    </div>
                    <button class="contact-btn">Contact Agent</button>
                </div>
            </div>
            <div class="property-card">
                <div class="property-image">🏢</div>
                <div class="property-details">
                    <div class="property-price">$285,000</div>
                    <div class="property-address">456 Maple Avenue, Downtown</div>
                    <div class="property-specs">
                        <span class="spec-item">🛏️ 2 Beds</span>
                        <span class="spec-item">🚿 2 Baths</span>
                        <span class="spec-item">📐 1,200 sqft</span>
                    </div>
                    <button class="contact-btn">Contact Agent</button>
                </div>
            </div>
            <div class="property-card">
                <div class="property-image">🏘️</div>
                <div class="property-details">
                    <div class="property-price">$650,000</div>
                    <div class="property-address">789 Pine Road, Lakeside</div>
                    <div class="property-specs">
                        <span class="spec-item">🛏️ 4 Beds</span>
                        <span class="spec-item">🚿 3 Baths</span>
                        <span class="spec-item">📐 2,400 sqft</span>
                    </div>
                    <button class="contact-btn">Contact Agent</button>
                </div>
            </div>
        </div>
    </div>
</body>
</html>
