
function displayBooks(books) {
    const tableBody = document.querySelector("#booksTable tbody");
    tableBody.innerHTML = "";  // Clear any existing data

    books.forEach(book => {
        const row = document.createElement("tr");
        row.innerHTML = `
            <td>${book.id}</td>
            <td>${book.title}</td>
            <td>${book.author}</td>
        `;
        tableBody.appendChild(row);
    });
}

// Function to load and display all books
function loadBooks() {
    fetch('/LibraryManagement/books')  // Replace 'YourProjectName' with your actual project name
        .then(response => response.json())
        .then(data => displayBooks(data))
        .catch(error => console.error("Error loading books:",error));
}

// Function to display books in the table

// Load books when the page is loaded
window.onload = loadBooks;