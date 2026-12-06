<%@ page import="java.util.List" %>
<%@ page import="model.FoundItem" %>

<!DOCTYPE html>
<html>

<head>

    <meta charset="UTF-8">

    <meta name="viewport"
          content="width=device-width, initial-scale=1.0">

    <title>Found Items | Campus Lost &amp; Find</title>

    <link
        href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
        rel="stylesheet">

    <link rel="stylesheet" href="/CampusLostAndFind/style.css">

</head>

<body>

    <!-- ===== NAVBAR ===== -->
    <nav class="navbar navbar-expand-lg navbar-light bg-white">

        <div class="container">

            <a class="navbar-brand" href="#">
                Campus Lost &amp; Find
            </a>

            <button class="navbar-toggler"
                    type="button"
                    data-bs-toggle="collapse"
                    data-bs-target="#navbarNav"
                    aria-controls="navbarNav"
                    aria-expanded="false"
                    aria-label="Toggle navigation">

                <span class="navbar-toggler-icon"></span>

            </button>

            <div class="collapse navbar-collapse"
                 id="navbarNav">

                <ul class="navbar-nav ms-auto">

                    <li class="nav-item">
                        <a class="nav-link" href="#">Home</a>
                    </li>

                    <li class="nav-item">
                        <a class="nav-link" href="#">Lost Items</a>
                    </li>

                    <li class="nav-item">
                        <a class="nav-link active" href="#">Found Items</a>
                    </li>

                    <li class="nav-item ms-lg-3">
                        <a class="btn btn-primary" href="#">Report Item</a>
                    </li>

                </ul>

            </div>

        </div>

    </nav>

    <!-- ===== PAGE HEADER ===== -->
    <div class="page-header">

        <h1>Found Items</h1>

        <p class="dashboard-subtitle mb-0">
            Browse items that have been found on campus
        </p>

    </div>

    <!-- ===== CONTENT ===== -->
    <div class="container mt-5">

        <div class="dashboard-section">

            <h3>Recently Found</h3>

            <p class="dashboard-subtitle">
                These items have been reported as found by the campus community.
            </p>

        </div>

        <%
            List<FoundItem> foundItems =
                (List<FoundItem>) request.getAttribute("foundItems");

            if (foundItems != null && !foundItems.isEmpty()) {
        %>

        <div class="row">

            <%
                for (FoundItem item : foundItems) {
            %>

            <div class="col-md-4 mb-4">

                <div class="card h-100">

                    <div class="card-body d-flex flex-column">

                        <div class="item-icon">
                            FOUND
                        </div>

                        <h5 class="card-title">
                            <%= item.getItemName() %>
                        </h5>

                        <p class="text-muted">
                            <%= item.getDescription() %>
                        </p>

                        <hr>

                        <p class="mb-2">
                            <strong>Category:</strong>
                            <%= item.getCategory() %>
                        </p>

                        <p class="mb-2">
                            <strong>Brand:</strong>
                            <%= item.getBrand() %>
                        </p>

                        <p class="mb-2">
                            <strong>Color:</strong>
                            <%= item.getColor() %>
                        </p>

                        <p class="mb-2">
                            <strong>Found Location:</strong>
                            <%= item.getFoundLocation() %>
                        </p>

                        <p class="mb-2">
                            <strong>Found Date:</strong>
                            <%= item.getFoundDate() %>
                        </p>

                        <div class="mt-auto pt-3">

                            <span class="badge
                                         <%= "claimed".equalsIgnoreCase(item.getStatus())
                                                ? "bg-success"
                                                : "bg-primary" %>">

                                <%= item.getStatus() %>

                            </span>

                        </div>

                    </div>

                </div>

            </div>

            <%
                }
            %>

        </div>

        <%
            } else {
        %>

        <div class="alert alert-info text-center">
            No found items available.
        </div>

        <%
            }
        %>

    </div>

    <!-- ===== FOOTER ===== -->
    <footer>

        <p>&copy; 2026 Campus Lost &amp; Find. All rights reserved.</p>

    </footer>

    <script
        src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js">
    </script>

</body>

</html>