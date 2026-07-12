<%@ page contentType="text/html;charset=UTF-8" language="java" isELIgnored="false" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Ticket</title>
    <style>
        body { font-family: Arial, sans-serif; background: #f4f4f4; margin: 0; padding: 20px; }
        .ticket { width: 450px; margin: 50px auto; background: white; border-radius: 12px; box-shadow: 0 4px 15px rgba(0,0,0,0.1); overflow: hidden; }
        .ticket-header { background: #2c7be5; color: white; padding: 20px; text-align: center; }
        .ticket-header.checkout { background: #28a745; }
        .ticket-header h2 { margin: 0; font-size: 22px; }
        .ticket-header p { margin: 5px 0 0; opacity: 0.85; font-size: 14px; }
        .ticket-body { padding: 25px; }
        .ticket-code { text-align: center; background: #f0f7ff; border: 2px dashed #2c7be5; border-radius: 8px; padding: 15px; margin-bottom: 20px; }
        .ticket-code h1 { margin: 0; color: #2c7be5; font-size: 36px; letter-spacing: 6px; }
        .ticket-code p { margin: 5px 0 0; color: #666; font-size: 13px; }
        .detail-row { display: flex; justify-content: space-between; padding: 10px 0; border-bottom: 1px solid #f0f0f0; font-size: 14px; }
        .detail-row:last-child { border-bottom: none; }
        .detail-label { color: #666; }
        .detail-value { font-weight: bold; color: #333; }
        .fee { color: #28a745; font-size: 18px; }
        .overtime { color: #dc3545; }
        .total { color: #2c7be5; font-size: 20px; }
        .discount-badge { background: #d4edda; color: #155724; padding: 3px 10px; border-radius: 20px; font-size: 12px; }
        .overtime-badge { background: #f8d7da; color: #721c24; padding: 3px 10px; border-radius: 20px; font-size: 12px; }
        .divider { border: none; border-top: 2px dashed #eee; margin: 10px 0; }
        .btn { display: block; text-align: center; margin-top: 20px; padding: 12px; background: #2c7be5; color: white; text-decoration: none; border-radius: 6px; font-size: 15px; }
        .btn:hover { background: #1a68d1; }
    </style>
</head>
<body>

<div class="ticket">

    <c:choose>
        <c:when test="${checkoutMode == true}">
            <div class="ticket-header checkout">
                <h2>✅ Checkout Successful!</h2>
                <p>Thank you for using Smart Parking</p>
            </div>
        </c:when>
        <c:otherwise>
            <div class="ticket-header">
                <h2>🎫 Booking Confirmed!</h2>
                <p>Smart Parking System</p>
            </div>
        </c:otherwise>
    </c:choose>

    <div class="ticket-body">

        <div class="ticket-code">
            <p>Booking Code</p>
            <h1>${bookingCode}</h1>
            <c:if test="${checkoutMode != true}">
                <p>Show this code at entry gate</p>
            </c:if>
        </div>

        <div class="detail-row">
            <span class="detail-label">Slot ID</span>
            <span class="detail-value">${slotId}</span>
        </div>

        <div class="detail-row">
            <span class="detail-label">Check-in Time</span>
            <span class="detail-value">${startTime}</span>
        </div>

        <c:if test="${checkoutMode == true}">
            <div class="detail-row">
                <span class="detail-label">Check-out Time</span>
                <span class="detail-value">${endTime}</span>
            </div>

            <div class="detail-row">
                <span class="detail-label">Total Duration</span>
                <span class="detail-value">${totalHours}</span>
            </div>

            <hr class="divider">

            <div class="detail-row">
                <span class="detail-label">Base Fee</span>
                <span class="detail-value fee">₹${baseFee}</span>
            </div>

            <div class="detail-row">
                <span class="detail-label">Overtime Fee</span>
                <span class="detail-value">
                    <c:choose>
                        <c:when test="${overtimeFee == '0.00'}">
                            <span style="color:#28a745;">₹0.00 (No overtime)</span>
                        </c:when>
                        <c:otherwise>
                            <span class="overtime">₹${overtimeFee} <span class="overtime-badge">Overtime!</span></span>
                        </c:otherwise>
                    </c:choose>
                </span>
            </div>

            <div class="detail-row">
                <span class="detail-label">Total Amount</span>
                <span class="detail-value total">₹${finalTotal}</span>
            </div>
        </c:if>

        <c:if test="${checkoutMode != true}">
            <div class="detail-row">
                <span class="detail-label">Vehicle Type</span>
                <span class="detail-value">
                    ${vehicleType}
                    <c:if test="${vehicleType == 'Electric'}">
                        <span class="discount-badge">50% OFF</span>
                    </c:if>
                </span>
            </div>
            <div class="detail-row">
                <span class="detail-label">Parking Fee</span>
                <span class="detail-value fee">₹${finalFee}</span>
            </div>
        </c:if>

        <a href="DashboardServlet" class="btn">Back to Dashboard</a>
    </div>
</div>

</body>
</html>