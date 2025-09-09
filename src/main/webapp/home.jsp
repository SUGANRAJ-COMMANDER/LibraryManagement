<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>𝑵𝒆𝒙𝒖𝒔 𝑳𝒊𝒃𝒓𝒂𝒓𝒚</title>
        <link rel="stylesheet" href="librarystyle.css">
        <link rel="stylesheet" href="https://fonts.googleapis.com/css?family=Trirong">
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0-beta3/css/all.min.css">
        <style>
            table tbody tr:nth-child(even) {
            background-color: #f9f9f9;
            }
            table tbody tr:nth-child(odd) {
            background-color: #ffffff;
            }
            table tbody td {
            padding: 12px;
            text-align: left;
            border: 1px solid #ddd;
            word-wrap: break-word;
            box-sizing: border-box;
            }
            table thead tr {
            height: 50px;
            text-align: center;
            }
            table tbody tr:hover {background-color: lightgreen;}
        </style>
    </head>
    <body>
        <div id="boxes">
            <section id="profilebox">
                <img src="images/no1.webp" id="profilephoto" alt="profilephoto">
                <span id="info">
                    <span id="userName" style="display:inline-block;margin-top:15px;margin-left: 15px;font-family: Trirong, serif;">NAME : <%= session.getAttribute("username") %></span>
                </span>
                <span id="info" style="margin-top:360px;">
                    <span id="userRegNo" style="display:inline-block;margin-top:15px;margin-left: 15px;font-family: Trirong, serif;">REG NO: <%= session.getAttribute("rollno") %></span>
                </span>
                <span id="info" style="margin-top:450px;">
                    <span id="userYear" style="display:inline-block;margin-top:15px;margin-left: 15px;font-family: Trirong, serif;">YEAR: <%= session.getAttribute("year") %></span>
                </span>
            </section>
            <section id="detailbox">
                <div class="container">
                    <h1>Library Book Search</h1>
                    <div class="search-container">
                        <input type="text" id="searchInput" class="search-bar" placeholder="Search for books...">
                        <i class="fas fa-search search-icon" onclick="searchBooks()"></i>
                    </div>
                    <div class="table-wrapper">
                        <table id="booksTable">
                            <thead>
                                <tr>
                                    <th>Book ID</th>
                                    <th>Title</th>
                                    <th>Author</th>
                                    <th>click me</th>
                                </tr>
                            </thead>
                            <tbody></tbody>
                        </table>
                    </div>
                </div>
            </section>
        </div>
        <script>
            var debounceTimer;
            function handleRequest(bookId) {
                console.log(`Requesting book with ID:`+ bookId);
                // Send a request to the server to process the book request
                const query = "bookId=" + encodeURIComponent(bookId);
                fetch(`/LibraryManagement/books?`+query, {
                    method: "POST", // Use POST for actions
                    headers: {
                        "Content-Type": "application/json",
                    },
                })
                .then(response => {
                    if (response.ok) {
                        alert("Book request submitted successfully!");
                    } else {
                        alert("Failed to submit the book request.");
                    }
                })
                .catch(error => {
                    console.error("Error:", error);
                });
            }
            
            function searchBooks() {
                const searchTerm = document.getElementById("searchInput").value.trim().toLowerCase();
                console.log("Search term:", searchTerm);  // Debugging line
                
                if (searchTerm) {
                    // Ensure you're building the query string correctly without JSP syntax
                    const query = "query=" + encodeURIComponent(searchTerm);  // Correct JavaScript string interpolation
                    fetch('/LibraryManagement/books?' + query)  // This will correctly send the query to the server
                        .then(response => response.json())
                        .then(data => {
                            displayBooks(data);  // Display fetched books
                        })
                        .catch(error => {
                            console.error("Error loading books:", error);
                        });
                } else {
                    loadBooks();  // If no search term, load all books
                }
            }
            
            function loadBooks() {
                fetch('/LibraryManagement/books')  // Fetch all books if no search term
                    .then(response => response.json())
                    .then(data => {
                        displayBooks(data);  // Display all books
                    })
                    .catch(error => {
                        console.error("Error loading books:", error);
                    });
            }
            
            function displayBooks(books) {
                const tableBody = document.querySelector("#booksTable tbody");
                tableBody.innerHTML = ""; // Clear previous results
            
                if (books.length === 0) {
                    const row = document.createElement("tr");
                    const cell = document.createElement("td");
                    cell.colSpan = 4; // Span across all columns
                    cell.textContent = "No books found"; // Show message
                    row.appendChild(cell);
                    tableBody.appendChild(row);
                } else {
                    books.forEach((book) => {
                        const row = document.createElement("tr");
            
                        // Book ID column
                        const idCell = document.createElement("td");
                        idCell.textContent = book.id || "N/A";
            
                        // Title column
                        const titleCell = document.createElement("td");
                        titleCell.textContent = book.title || "No Title";
            
                        // Author column
                        const authorCell = document.createElement("td");
                        authorCell.textContent = book.author || "No Author";
            
                        // "Click me" (Request Button) column
                        const buttonCell = document.createElement("td");
                        const requestButton = document.createElement("button");
                        requestButton.textContent = "Request";
                        requestButton.className = "request-button"; // Add a class for styling
                        requestButton.onclick = () => {
                            handleRequest(book.id); // Pass the book ID to the handler
                        };
                        buttonCell.appendChild(requestButton);
            
                        // Append cells to the row
                        row.appendChild(idCell);
                        row.appendChild(titleCell);
                        row.appendChild(authorCell);
                        row.appendChild(buttonCell);
            
                        tableBody.appendChild(row);
                    });
                }
            }
            
            
            document.getElementById("searchInput").addEventListener("input", function () {
                const searchTerm = this.value.toLowerCase();  // Get the input value and convert to lowercase
            
                // Clear previous debounce timer to avoid sending too many requests
                clearTimeout(debounceTimer);
            
                // Set a new debounce timer
                debounceTimer = setTimeout(function () {
                    if (searchTerm) {
                        searchBooks(searchTerm);  // If there's text, search for matching books
                    } else {
                        loadBooks();  // If no text, load all books
                    }
                }, 500);  // Wait 500ms after the user stops typing
            });
            
            
            window.onload = loadBooks;  // Initialize the table when page loads
        </script>
    </body>
</html>