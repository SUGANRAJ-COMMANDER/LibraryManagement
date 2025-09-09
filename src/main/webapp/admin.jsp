<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>ADMIN PAGE</title>
    <link rel="stylesheet" href="admin.css">
</head>
<body>
<header>
    <h1>CSE-LIBRARY</h1>
</header>

<section id="initialer">
    <form id="boxer">
        <table>
            <tr>
                <td><button type="button" id="addStudentBtn">ADD STUDENTS</button></td>
                <td><button type="button" id="deleteStudentBtn">DELETE STUDENTS</button></td>
            </tr>
            <tr>
                <td><button type="button" id="updateStudentBtn">UPDATE STUDENTS</button></td>
                <td><button type="button" id="addBookBtn">ADD BOOK</button></td>
            </tr>
            <tr>
                <td><button type="button" id="deleteBookBtn">DELETE BOOK</button></td>
                <td><button type="button" id="updateBookBtn">UPDATE BOOK</button></td>
            </tr>
            <tr>
                <td><button type="button" id="requestDetailsBtn">REQUEST DETAILS</button></td>
                <td><button type="button" id="studentListBtn">STUDENTS LIST</button></td>
            </tr>
            <tr>
                <td><button type="button" id="transactionListBtn">TRANSACTION DETAILS</button></td>
            </tr>
        </table>
    </form>
</section>

<section id="worker">
	<div style="text-align:center;cursor:pointer;margin-top:90px;font-size: 23px;">
	<h3>THIS IS ADMIN PAGE</h3>
	<p>In this section we are able to access the database library</p>
	<img src="images/images.jpeg" style="width:700px;height:200px;">
	</div>
    <div id="addStudent" class="content-section">
        <h2>ADD STUDENT</h2>
        <form class="box1" action="adminRegister" method="post">
        	<input type="hidden" name="action" value="register">
            <table id="box">
                <tr><td><label>NAME:</label></td><td><input type="text" id="name" name="name" placeholder="ex: ram"></td></tr>
                <tr><td><label>ROLLNO:</label></td><td><input type="number" id="rollno" name="rollno" placeholder="ex: 1"></td></tr>
                <tr><td><label>YEAR:</label></td><td><input type="number" id="year" name="year" placeholder="ex: 3"></td></tr>
                <tr><td><label>PH-NO:</label></td><td><input type="text" id="phno" name="phno" placeholder="Enter phone no" autocomplete="tel"></td></tr>
                <tr><td><label>PASSWORD:</label></td><td><input type="password" id="password" name="password" placeholder="Enter password" autocomplete="current-password"></td></tr>
                <tr><td colspan="2"><button type="submit" value="adminRegister">ADD STUDENT</button></td></tr>
            </table>
        </form>
        <button class="close-btn">CLOSE</button>
    </div>

    <div id="updateStudent" class="content-section">
        <h2>UPDATE STUDENT</h2>
		<form class="box1" action="adminRegister" method="post">
		<input type="hidden" name="action" value="update">
		<table id="box">
			<tr><td><label>NAME:</label></td><td><input type="text" name="name" placeholder="ex: ram"></td></tr>
            <tr><td><label>ROLLNO:</label></td><td><input type="number" name="rollno" placeholder="ex: 1"></td></tr>
			<tr><td><label>YEAR:</label></td><td><input type="number" name="year" placeholder="ex: 3"></td></tr>
			<tr><td><label>PH-NO:</label></td><td><input type="text" name="phno" placeholder="Enter phone no" autocomplete="tel"></td></tr>
			<tr><td><label>PASSWORD:</label></td><td><input type="password" name="password" placeholder="Enter password" autocomplete="current-password"></td></tr>
			<tr><td colspan="2"><button type="submit">UPDATE STUDENT</button></td></tr>
		</table>
		</form>
        <button class="close-btn">CLOSE</button>
    </div>

    <div id="deleteStudent" class="content-section">
    <h2>DELETE STUDENT</h2>
    <form class="box1" action="adminRegister" method="post">
    	<input type="hidden" name="action" value="delete">
        <table id="box">
            <tr><td><label>ROLLNO:</label></td><td><input type="number" name="rollno" placeholder="ex: 1" required></td></tr>
            <tr><td><label>YEAR:</label></td><td><input type="number" name="year" placeholder="ex: 3" required></td></tr>
            <tr><td colspan="2"><button type="submit">DELETE STUDENT</button></td></tr>
        </table>
    </form>
    <button class="close-btn">CLOSE</button>
</div>


    <div id="addBook" class="content-section">
    <h2>ADD BOOK</h2>
    <form class="box1" action="adminBook" method="post">
        <input type="hidden" name="action" value="add">
        <table id="box">
            <tr><td><label>BOOK TITLE: </label></td><td><input type="text" name="title" placeholder="ex: JAVA COMPLETE REFERENCE" required></td></tr>
            <tr><td><label>AUTHOR: </label></td><td><input type="text" name="author" placeholder="ex: JAMES" required></td></tr>
            <tr><td colspan="2"><button type="submit">ADD BOOK</button></td></tr>
        </table>
    </form>
    <button class="close-btn">CLOSE</button>
</div>

<div id="updateBook" class="content-section">
    <h2>UPDATE BOOK</h2>
    <form class="box1" action="adminBook" method="post">
        <input type="hidden" name="action" value="update">
        <table id="box">
            <tr><td><label>BOOK ID: </label></td><td><input type="number" name="id" placeholder="ex: 1" required></td></tr>
            <tr><td><label>TITLE: </label></td><td><input type="text" name="title" placeholder="ex: JAVA COMPLETE REFERENCE"></td></tr>
            <tr><td><label>AUTHOR: </label></td><td><input type="text" name="author" placeholder="ex: JAMES"></td></tr>
            <tr><td colspan="2"><button type="submit">UPDATE BOOK</button></td></tr>
        </table>
    </form>
    <button class="close-btn">CLOSE</button>
</div>

<div id="deleteBook" class="content-section">
    <h2>DELETE BOOK</h2>
    <form class="box1" action="adminBook" method="post">
        <input type="hidden" name="action" value="delete">
        <table id="box">
            <tr><td><label>BOOK ID: </label></td><td><input type="number" name="id" placeholder="ex: 1" required></td></tr>
            <tr><td colspan="2"><button type="submit">DELETE BOOK</button></td></tr>
        </table>
    </form>
    <button class="close-btn">CLOSE</button>
</div>


    <div id="requestDetails" class="content-section">
    <h2>REQUEST DETAILS</h2>
    <table id="booksTable" class="booksTable">
        <thead>
            <tr>
                <th>S.NO</th>
                <th>STUDENT ID</th>
                <th>BOOK ID</th>
                <th>DATE</th>
                <th>ACCEPT</th>
                <th>REJECT</th>
            </tr>
        </thead>
        <tbody>
        </tbody>
    </table>
    <button class="close-btn">CLOSE</button>
</div>

    <div id="studentList" class="content-section">
        <h2>STUDENTS LIST</h2>
        <table id="booksTable1" class="booksTable">
			<thead>
				<tr>
					<th style="width: 30px;">ID</th>
					<th style="width: 70px;">ROLLNO</th>
					<th style="width: 180px;">NAME</th>
					<th style="width:40px;">YEAR</th>
					<th style="width:100px;">PHONE NO</th>
					<th style="width:100px;">BOOK COUNT</th>
				</tr>
			</thead>
			
			<tbody>
			</tbody>
		</table>
        <button class="close-btn">CLOSE</button>
    </div>
    <div id="transactionList" class="content-section">
    <h2>TRANSACTION LIST</h2>
    <table id="transactionTable" class="booksTable">
        <thead>
            <tr>
                <th>ID</th>
                <th>Student ID</th>
                <th>Book ID</th>
                <th>Issue Date</th>
                <th>Return Date</th>
                <th>Fine</th>
            </tr>
        </thead>
        <tbody></tbody>
    </table>
    <button class="close-btn">CLOSE</button>
</div>
    
</section>

<script>
document.getElementById('requestDetailsBtn').addEventListener('click', function () {
    fetchRequestDetails();
});

document.getElementById('studentListBtn').addEventListener('click',function () {
	fetchStudentDetails();
});


function fetchRequestDetails() {
    fetch('/LibraryManagement/requestDetails')
        .then(response => {
            if (!response.ok) {
                throw new Error('Network response was not ok');
            }
            return response.json();
        })
        .then(data => {
            const tableBody = document.querySelector('#booksTable tbody');
            tableBody.innerHTML = '';

            if (data.length === 0) {
                const row = document.createElement("tr");
                const cell = document.createElement("td");
                cell.colSpan = 6;
                cell.textContent = "No requests found";
                row.appendChild(cell);
                tableBody.appendChild(row);
            } else {
                data.forEach((request, index) => {
                    const row = document.createElement('tr');
                    const serialNoCell = document.createElement('td');
                    serialNoCell.textContent = request.serialNo || 'N/A';
                    const studentIdCell = document.createElement('td');
                    studentIdCell.textContent = request.studentId || 'No Student ID';
                    const bookIdCell = document.createElement('td');
                    bookIdCell.textContent = request.bookId || 'No Book ID';
                    const requestDateCell = document.createElement('td');
                    requestDateCell.textContent = request.requestDate || 'No Date';


                    const acceptButtonCell = document.createElement('td');
                    const acceptButton = document.createElement('button');
                    acceptButton.textContent = 'Accept';
                    acceptButton.className = 'accept-btn';
                    acceptButton.setAttribute('data-id', request.serialNo);
                    acceptButton.addEventListener('click', () => handleAccept(request.serialNo, row));

                    const rejectButtonCell = document.createElement('td');
                    const rejectButton = document.createElement('button');
                    rejectButton.textContent = 'Reject';
                    rejectButton.className = 'reject-btn';
                    rejectButton.setAttribute('data-id', request.serialNo);
                    rejectButton.addEventListener('click', () => handleReject(request.serialNo, row));

                    acceptButtonCell.appendChild(acceptButton);
                    rejectButtonCell.appendChild(rejectButton);

                    row.appendChild(serialNoCell);
                    row.appendChild(studentIdCell);
                    row.appendChild(bookIdCell);
                    row.appendChild(requestDateCell);
                    row.appendChild(acceptButtonCell);
                    row.appendChild(rejectButtonCell);
                    tableBody.appendChild(row);
                });
            }
        })
        .catch(error => {
            console.error('Error fetching request details:', error);
            const tableBody = document.querySelector('#requestDetails tbody');
            tableBody.innerHTML = ''; // Clear previous results
            const row = document.createElement("tr");
            const cell = document.createElement("td");
            cell.colSpan = 6;
            cell.textContent = "Error fetching request details. Please try again.";
            row.appendChild(cell);
            tableBody.appendChild(row);
        });
}


function fetchStudentDetails() {
    fetch('/LibraryManagement/StudentServlet')
        .then(response => {
            if (!response.ok) {
                throw new Error('Network response was not ok');
            }
            return response.json();
        })
        .then(students => {
            const tableBody = document.querySelector("#booksTable1 tbody");
            tableBody.innerHTML = ""; // Clear previous results
        
            if (students.length === 0) {
                const row = document.createElement("tr");
                const cell = document.createElement("td");
                cell.colSpan = 6; // Span across all columns
                cell.textContent = "No students found";
                row.appendChild(cell);
                tableBody.appendChild(row);
            } else {
                students.forEach(student => {
                    const row = document.createElement("tr");
        
                    // ID column
                    const idCell = document.createElement("td");
                    idCell.textContent = student.id || "N/A";
        
                    // Roll Number column
                    const rollNoCell = document.createElement("td");
                    rollNoCell.textContent = student.rollno || "N/A";
        
                    // Name column
                    const nameCell = document.createElement("td");
                    nameCell.textContent = student.name || "N/A";
        
                    // Year column
                    const yearCell = document.createElement("td");
                    yearCell.textContent = student.year || "N/A";
        
                    // Phone Number column
                    const phoneCell = document.createElement("td");
                    phoneCell.textContent = student.phone || "N/A";
        
                    // Book Count column
                    const bookCountCell = document.createElement("td");
                    bookCountCell.textContent = student.bookcount || "0";
        
                    // Append cells to the row
                    row.appendChild(idCell);
                    row.appendChild(rollNoCell);
                    row.appendChild(nameCell);
                    row.appendChild(yearCell);
                    row.appendChild(phoneCell);
                    row.appendChild(bookCountCell);
        
                    tableBody.appendChild(row);
                });
            }
        })
        .catch(error => {
            console.error("Error fetching student details:", error);
        });
}

document.getElementById("transactionListBtn").addEventListener("click", fetchTransactions);

function fetchTransactions() {
    fetch('/LibraryManagement/TransactionServlet')
        .then(response => response.json())
        .then(data => displayTransactions(data))
        .catch(error => console.error('Error fetching transactions:', error));
}

function displayTransactions(transactions) {
    const tableBody = document.querySelector("#transactionTable tbody");
    tableBody.innerHTML = ""; // Clear previous results

    if (transactions.length === 0) {
        const row = document.createElement("tr");
        const cell = document.createElement("td");
        cell.colSpan = 6; // Span across all columns
        cell.textContent = "No transactions found";
        row.appendChild(cell);
        tableBody.appendChild(row);
    } else {
        transactions.forEach(transaction => {
            const row = document.createElement("tr");

            const idCell = document.createElement("td");
            idCell.textContent = transaction.id || "N/A";

            const studentIdCell = document.createElement("td");
            studentIdCell.textContent = transaction.student_id || "N/A";

            const bookIdCell = document.createElement("td");
            bookIdCell.textContent = transaction.book_id || "N/A";

            const issueDateCell = document.createElement("td");
            issueDateCell.textContent = transaction.issue_date || "N/A";

            const returnDateCell = document.createElement("td");
            if (transaction.return_date) {
                returnDateCell.textContent = transaction.return_date;
            } else {
            	const returnButton = document.createElement("button");
            	returnButton.textContent = 'Return';
            	returnButton.className = 'return-btn';
            	returnButton.setAttribute('data-id', transaction.id); // Make sure transaction ID is set
            	returnButton.addEventListener('click', function() {
            	    const transactionId = this.getAttribute('data-id'); // Get transaction ID from the button
            	    returnBook(transactionId); // Pass the transaction ID to the returnBook function
            	});
            	returnDateCell.appendChild(returnButton);

            }

            const fineCell = document.createElement("td");
            fineCell.textContent = transaction.fine || "0";

            // Append cells to the row
            row.appendChild(idCell);
            row.appendChild(studentIdCell);
            row.appendChild(bookIdCell);
            row.appendChild(issueDateCell);
            row.appendChild(returnDateCell);
            row.appendChild(fineCell);

            tableBody.appendChild(row);
        });
    }
}


//Function to handle book return
function returnBook(transactionId) {
    if (!transactionId) {
        alert('Transaction ID is missing!');
        return;
    }

    fetch('/LibraryManagement/ReturnBookServlet', {
        method: 'POST',
        headers: {
            'Content-Type': 'application/x-www-form-urlencoded'
        },
        body: 'transactionId=' + transactionId

    })
    .then(response => {
        if (!response.ok) {
            return response.json().then(err => { throw new Error(err.message || 'Failed to return book'); });
        }
        return response.json();
    })
    .then(data => {
        if (data.success) {
        	const returnDateCell = document.querySelector(`#returnDate-${transactionId}`);
        	if (returnDateCell) {
        	    returnDateCell.textContent = data.return_date;
        	} else {
        	    console.error(`Element with ID returnDate-${transactionId} not found.`);
        	}

        } else {
            alert("Failed to return book: " + data.message);
        }
    })
    .catch(error => console.error('Error returning book:', error));
}



// Function to handle the reject button click
function handleReject(serialNo, row) {
    console.log(`Rejecting request with serialNo: ` + serialNo);

    if (!confirm(`Are you sure you want to reject request ${serialNo}?`)) return;

    const query = "serialNo=" + encodeURIComponent(serialNo);
    
    fetch(`/LibraryManagement/rejectRequest?` + query, {
        method: 'DELETE',
    })
    .then(response => {
        if (!response.ok) {
            return response.json().then(err => { throw new Error(err.message || 'Failed to delete request'); });
        }
        return response.json();
    })
    .then(data => {
        console.log(data.message);
        row.remove(); // Remove row from UI after successful deletion
        alert(`Request ${serialNo} rejected successfully.`);
    })
    .catch(error => {
        console.error('Error deleting request:', error);
        alert(error.message || 'Failed to reject request. Please try again.');
    });
}

function handleAccept(serialNo, row) {
    if (!confirm(`Are you sure you want to accept request ${serialNo}?`)) return;

    const query = "serialNo=" + encodeURIComponent(serialNo);
    
    fetch(`/LibraryManagement/acceptRequest?` + query, {
        method: 'POST',
    })
    .then(response => {
        if (!response.ok) {
            return response.json().then(err => { throw new Error(err.message || 'Failed to accept request'); });
        }
        return response.json();
    })
    .then(data => {
        console.log(data.message);
        row.remove();
        alert(`Request ${serialNo} accepted successfully.`);
    })
    .catch(error => {
        console.error('Error accepting request:', error);
        alert(error.message || 'Failed to accept request. Please try again.');
    });
}





// Add button styles dynamically
const style = document.createElement('style');
style.textContent = `
  .accept-btn {
    background-color: #4CAF50;
    border: none;
    color: white;
    padding: 10px 20px;
    font-size: 16px;
    margin: 4px 2px;
    cursor: pointer;
    border-radius: 5px;
    transition: background-color 0.3s ease;
  }

  .accept-btn:hover {
    background-color: #367c39;
  }

  .reject-btn {
    background-color: #f44336;
    border: none;
    color: white;
    padding: 10px 20px;
    font-size: 16px;
    margin: 4px 2px;
    cursor: pointer;
    border-radius: 5px;
    transition: background-color 0.3s ease;
  }

  .reject-btn:hover {
    background-color: #c43228;
  }
`;
document.head.appendChild(style);



    const sections = {
        addStudent: document.getElementById('addStudent'),
        updateStudent: document.getElementById('updateStudent'),
        deleteStudent: document.getElementById('deleteStudent'),
        addBook: document.getElementById('addBook'),
        updateBook: document.getElementById('updateBook'),
        deleteBook: document.getElementById('deleteBook'),
        requestDetails: document.getElementById('requestDetails'),
        studentList: document.getElementById('studentList'),
        transactionList: document.getElementById('transactionList')
    };

    const buttons = {
        addStudentBtn: document.getElementById('addStudentBtn'),
        updateStudentBtn: document.getElementById('updateStudentBtn'),
        deleteStudentBtn: document.getElementById('deleteStudentBtn'),
        addBookBtn: document.getElementById('addBookBtn'),
        updateBookBtn: document.getElementById('updateBookBtn'),
        deleteBookBtn: document.getElementById('deleteBookBtn'),
        requestDetailsBtn: document.getElementById('requestDetailsBtn'),
        studentListBtn: document.getElementById('studentListBtn'),
        transactionListBtn: document.getElementById('transactionListBtn')
    };
	
    Object.entries(buttons).forEach(([btnId, btn]) => {
        btn.addEventListener('click', () => {
            hideAllSections();
            const sectionId = btnId.replace('Btn', '');
            showSection(sections[sectionId]);
        });
    });

    document.querySelectorAll('.close-btn').forEach(btn => {
        btn.addEventListener('click', (e) => {
            const section = e.target.closest('.content-section');
            hideSection(section);
        });
    });

    function showSection(section) {
        section.classList.remove('fade-out');
        section.classList.add('fade-in');
        section.style.display = 'block';
    }

    function hideSection(section) {
        section.classList.remove('fade-in');
        section.classList.add('fade-out');
        section.addEventListener('animationend', () => {
            if (section.classList.contains('fade-out')) {
                section.style.display = 'none';
            }
        }, { once: true });
    }

    function hideAllSections() {
        Object.values(sections).forEach(section => hideSection(section));
    }
</script>
</body>
</html>
