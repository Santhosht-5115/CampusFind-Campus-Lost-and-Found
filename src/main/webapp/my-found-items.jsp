<%@ page import="java.util.List" %>
<%@ page import="model.FoundItem" %>

<!DOCTYPE html>
<html>

<head>

    <meta charset="UTF-8">

    <title>My Found Items</title>

    <link
        href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
        rel="stylesheet">
        
   <style>
   :root {
  --primary: #4f46e5;
  --primary-dark: #4338ca;
  --text-dark: #1e293b;
  --text-muted: #64748b;
}

body {
  background: linear-gradient(180deg, #eef0fd 0%, #ffffff 60%);
  font-family: -apple-system, "Segoe UI", Roboto, sans-serif;
  color: var(--text-dark);
}

/* Page heading */
h2.text-center {
  font-weight: 800;
  color: var(--text-dark);
  margin-bottom: 2rem !important;
}

/* Item cards */
.card {
  background: #ffffff;
  border: none;
  border-radius: 16px;
  transition: transform 0.2s ease, box-shadow 0.2s ease;
}

.card:hover {
  transform: translateY(-4px);
  box-shadow: 0 12px 24px rgba(79, 70, 229, 0.15) !important;
}

.card-body h5 {
  font-weight: 700;
  color: var(--primary);
  margin-bottom: 0.75rem;
}

.card-body p {
  margin-bottom: 0.5rem;
  font-size: 0.9rem;
  color: var(--text-muted);
}

.card-body p strong {
  color: var(--text-dark);
  font-weight: 600;
}

/* Empty state alert */
.alert-info {
  background: #eef0fd;
  border: none;
  color: var(--primary);
  font-weight: 600;
  border-radius: 12px;
  padding: 1.5rem;
}</style>
</head>

<body>

<div class="container mt-5">

    <h2 class="text-center mb-4">
        My Found Items
    </h2>

    <div class="row">

        <%
            List<FoundItem> items =
                (List<FoundItem>) request.getAttribute("foundItems");

            if (items != null && !items.isEmpty()) {

                for (FoundItem item : items) {
        %>

        <div class="col-md-4 mb-4">

            <div class="card shadow">

                <div class="card-body">

                    <h5>
                        <%= item.getItemName() %>
                    </h5>

                    <p>
                        <strong>Category:</strong>
                        <%= item.getCategory() %>
                    </p>

                    <p>
                        <strong>Brand:</strong>
                        <%= item.getBrand() %>
                    </p>

                    <p>
                        <strong>Color:</strong>
                        <%= item.getColor() %>
                    </p>

                    <p>
                        <strong>Location:</strong>
                        <%= item.getFoundLocation() %>
                    </p>

                    <p>
                        <strong>Date:</strong>
                        <%= item.getFoundDate() %>
                    </p>

                    <p>
                        <strong>Status:</strong>
                        <%= item.getStatus() %>
                    </p>

                </div>

            </div>

        </div>

        <%
                }

            } else {
        %>

        <div class="alert alert-info text-center">

            You have not reported any found items.

        </div>

        <%
            }
        %>

    </div>

</div>

</body>

</html>