<%@ page import="com.item.itemserviceservlet.model.Item" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Item Details</title>
    <style>
        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background: linear-gradient(135deg, #6a11cb 0%, #2575fc 100%);
            margin: 0;
            padding: 0;
            min-height: 100vh;
            display: flex;
            justify-content: center;
            align-items: center;
        }

        .card {
            background: #fff;
            max-width: 450px;
            width: 100%;
            padding: 25px;
            border-radius: 16px;
            box-shadow: 0 10px 25px rgba(0,0,0,0.2);
            animation: fadeIn 0.8s ease-in-out;
        }

        h2 {
            text-align: center;
            margin-bottom: 20px;
            color: #6a11cb;
        }

        .detail {
            margin: 12px 0;
            padding: 12px;
            border-radius: 8px;
            background: #f0f4ff;
            display: flex;
            justify-content: space-between;
            align-items: center;
            transition: transform 0.2s;
        }

        .detail:hover {
            transform: translateX(5px);
            background: #e0e7ff;
        }

        .label {
            font-weight: bold;
            color: #444;
        }

        .value {
            font-size: 1.1em;
            color: #222;
        }

        .btn {
            display: inline-block;
            margin-top: 20px;
            padding: 10px 18px;
            border: none;
            border-radius: 8px;
            background: linear-gradient(135deg, #ff512f, #dd2476);
            color: #fff;
            font-size: 15px;
            font-weight: bold;
            cursor: pointer;
            text-decoration: none;
            text-align: center;
            transition: 0.3s;
        }

        .btn:hover {
            transform: scale(1.05);
            background: linear-gradient(135deg, #dd2476, #ff512f);
        }

        @keyframes fadeIn {
            from {opacity: 0; transform: translateY(-20px);}
            to {opacity: 1; transform: translateY(0);}
        }
    </style>
</head>
<body>
<%
    Item item = (Item) request.getAttribute("item");
    if (item != null) {
%>
<div class="card">
    <h2>✨ Item Details ✨</h2>
    <div class="detail"><span class="label">Name:</span><span class="value"><%= item.getName() %></span></div>
    <div class="detail"><span class="label">Price:</span><span class="value">$<%= item.getPrice() %></span></div>
    <div class="detail"><span class="label">Total Number:</span><span class="value"><%= item.getTotal_number() %></span></div>

    <a href="ItemController?action=getItems" class="btn">🔙 Back to Items</a>
</div>
<%
} else {
%>
<h2 style="color: #fff; text-align:center;">❌ No item found!</h2>
<%
    }
%>
</body>
</html>
