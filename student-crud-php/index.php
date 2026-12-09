<?php
$conn = mysqli_connect("localhost", "root", "", "college");
if (!$conn) {
    die("Connection failed");
}
echo "<h2>Student Database</h2>";
// CREATE
if (isset($_GET['add'])) {
    mysqli_query($conn,
        "INSERT INTO student VALUES (2, 'Priya', 90)");
}
// UPDATE
if (isset($_GET['update'])) {
    mysqli_query($conn,
        "UPDATE student SET marks=95 WHERE id=1");
}

// DELETE
if (isset($_GET['delete'])) {
    mysqli_query($conn,
        "DELETE FROM student WHERE id=1");
}
// READ
$result = mysqli_query($conn, "SELECT * FROM student");
while ($row = mysqli_fetch_assoc($result)) {
    echo $row['id']." - ".$row['name']." - ".$row['marks']."<br>";
}
echo "<br><a href='?add=1'>Create</a><br>";
echo "<a href='?update=1'>Update</a><br>";
echo "<a href='?delete=1'>Delete</a><br>";
mysqli_close($conn);
?>
//sudo cp -rf ./student-crud-php /var/www/html/   
