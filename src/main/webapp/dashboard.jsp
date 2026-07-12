<%@ page contentType="text/html;charset=UTF-8" language="java" isELIgnored="false" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Smart Parking Dashboard</title>
    <style>
        body { font-family: Arial, sans-serif; background: #f4f4f4; margin: 0; padding: 20px; }
        .header { display: flex; justify-content: space-between; align-items: center; background: #2c7be5; color: white; padding: 15px 20px; border-radius: 8px; margin-bottom: 20px; }
        .header h2 { margin: 0; }
        .header a { color: white; text-decoration: none; background: rgba(255,255,255,0.2); padding: 8px 15px; border-radius: 4px; }
        .legend { margin-bottom: 15px; }
        .legend span { display: inline-block; padding: 5px 15px; border-radius: 4px; margin-right: 10px; font-size: 14px; }
        .green { background: #28a745; color: white; }
        .red { background: #dc3545; color: white; }
        .grid { display: grid; grid-template-columns: repeat(5, 1fr); gap: 15px; }
        .slot { padding: 20px; border-radius: 8px; text-align: center; font-weight: bold; }
        .slot-empty { background: #28a745; color: white; cursor: pointer; }
        .slot-empty:hover { background: #218838; }
        .slot-occupied { background: #dc3545; color: white; cursor: not-allowed; }
        .slot-type { font-size: 12px; font-weight: normal; margin-top: 5px; }
        .info { margin-bottom: 20px; background: white; padding: 15px; border-radius: 8px; }
    </style>
</head>
<body>
<c:if test="${not empty errorMsg}">
    <div style="background:#f8d7da; color:#721c24; padding:12px 20px; margin-bottom:15px; border-radius:6px;">
        ${errorMsg}
    </div>
</c:if>

    <div class="header">
        <h2>Smart Parking System</h2>
        <div>
            Welcome, ${sessionScope.userName} |
            <a href="LogoutServlet">Logout</a>
        </div>
    </div>

    <div class="info">
    <c:if test="${not empty activeBooking}">
        <div style="background:#fff3cd; color:#856404; padding:12px 20px; margin-bottom:15px; border-radius:6px; display:flex; justify-content:space-between; align-items:center;">
            <span>You have an active booking at slot <strong>${activeBooking}</strong></span>
            <a href="CheckoutServlet" style="background:#dc3545; color:white; padding:8px 16px; border-radius:4px; text-decoration:none;">Checkout</a>
        </div>
    </c:if>
        <strong>Vehicle Type:</strong> ${sessionScope.vehicleType} &nbsp;|&nbsp;
        <c:choose>
            <c:when test="${sessionScope.vehicleType == 'Electric'}">
                <strong style="color:green;">You get 50% discount on parking fee!</strong>
            </c:when>
            <c:when test="${sessionScope.vehicleType == 'Diesel'}">
                <strong style="color:orange;">Premium rate applies for Diesel vehicles.</strong>
            </c:when>
            <c:otherwise>
                <strong>Standard parking rate applies.</strong>
            </c:otherwise>
        </c:choose>
    </div>

    <div class="legend">
        <span class="green">● Available</span>
        <span class="red">● Occupied</span>
    </div>

    <div class="grid">
        <c:forEach items="${slotList}" var="slot">
            <c:choose>
                <c:when test="${slot.status == 0}">
                    <div class="slot slot-empty"
                         onclick="window.location='BookingServlet?slotId=${slot.slotId}'">
                        ${slot.slotId}
                        <div class="slot-type">${slot.slotType}</div>
                        <div class="slot-type">Click to Book</div>
                    </div>
                </c:when>
                <c:otherwise>
                    <div class="slot slot-occupied">
                        ${slot.slotId}
                        <div class="slot-type">${slot.slotType}</div>
                        <div class="slot-type">Occupied</div>
                    </div>
                </c:otherwise>
            </c:choose>
        </c:forEach>
    </div>

</body>

</html>