<?php
mysqli_report(MYSQLI_REPORT_ERROR | MYSQLI_REPORT_STRICT);

$host = "localhost";
$user = "root";
$pass = "";
$db   = "college";

try {
    $conn = mysqli_connect($host, $user, $pass, $db);
} catch (mysqli_sql_exception $e) {
    die("Connection failed: " . htmlspecialchars($e->getMessage()));
}

$status = "";

if ($_SERVER["REQUEST_METHOD"] === "POST") {
    $action = $_POST["action"] ?? "";

    try {
        // CREATE
        if ($action === "create") {
            $id = (int) ($_POST["id"] ?? 0);
            $name = trim($_POST["name"] ?? "");
            $marks = (int) ($_POST["marks"] ?? 0);

            if ($id > 0 && $name !== "") {
                $stmt = mysqli_prepare($conn, "INSERT INTO student (id, name, marks) VALUES (?, ?, ?)");
                mysqli_stmt_bind_param($stmt, "isi", $id, $name, $marks);
                mysqli_stmt_execute($stmt);
                mysqli_stmt_close($stmt);
                $status = "Added student ID $id.";
            } else {
                $status = "Please enter a valid positive ID and name.";
            }
        }

        // UPDATE
        if ($action === "update") {
            $id = (int) ($_POST["id"] ?? 0);
            $name = trim($_POST["name"] ?? "");
            $marks = (int) ($_POST["marks"] ?? 0);

            if ($id > 0 && $name !== "") {
                $stmt = mysqli_prepare($conn, "UPDATE student SET name = ?, marks = ? WHERE id = ?");
                mysqli_stmt_bind_param($stmt, "sii", $name, $marks, $id);
                mysqli_stmt_execute($stmt);
                $affected = mysqli_stmt_affected_rows($stmt);
                mysqli_stmt_close($stmt);
                $status = $affected > 0 ? "Updated student ID $id." : "No changes or student ID $id not found.";
            }
        }

        // DELETE
        if ($action === "delete") {
            $id = (int) ($_POST["id"] ?? 0);
            if ($id > 0) {
                $stmt = mysqli_prepare($conn, "DELETE FROM student WHERE id = ?");
                mysqli_stmt_bind_param($stmt, "i", $id);
                mysqli_stmt_execute($stmt);
                mysqli_stmt_close($stmt);
                $status = "Deleted student ID $id.";
            }
        }
    } catch (mysqli_sql_exception $e) {
        $status = "Database error: " . $e->getMessage();
    }
}

// READ
$result = mysqli_query($conn, "SELECT id, name, marks FROM student ORDER BY id ASC");
$students = mysqli_fetch_all($result, MYSQLI_ASSOC);
mysqli_free_result($result);
mysqli_close($conn);
?>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Student Database CRUD</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 30px; }
        table { border-collapse: collapse; margin-top: 16px; min-width: 460px; }
        th, td { border: 1px solid #cbd5e1; padding: 8px 10px; text-align: left; }
        th { background: #1e40af; color: #ffffff; }
        input { padding: 4px 6px; margin-right: 6px; }
        button { padding: 5px 10px; cursor: pointer; }
        .msg { margin: 10px 0; font-weight: bold; color: #1e3a8a; }
        .inline-form { display: inline; }
    </style>
</head>
<body>
    <h2>Student Database</h2>

    <?php if ($status !== ""): ?>
        <p class="msg"><?= htmlspecialchars($status) ?></p>
    <?php endif; ?>

    <!-- Create Form -->
    <h3>Add New Student</h3>
    <form method="POST">
        <input type="hidden" name="action" value="create">
        ID: <input type="number" name="id" required min="1" style="width: 70px;">
        Name: <input type="text" name="name" required maxlength="30">
        Marks: <input type="number" name="marks" required min="0" max="100" style="width: 70px;">
        <button type="submit">Create</button>
    </form>

    <!-- Read / Update / Delete Table -->
    <h3>Student Records</h3>
    <table>
        <thead>
            <tr>
                <th>ID</th>
                <th>Name</th>
                <th>Marks</th>
                <th>Actions</th>
            </tr>
        </thead>
        <tbody>
            <?php if (empty($students)): ?>
                <tr><td colspan="4">No student records found.</td></tr>
            <?php else: ?>
                <?php foreach ($students as $row): ?>
                    <?php $rowId = (int) $row["id"]; ?>
                    <tr>
                        <td><?= $rowId ?></td>
                        <td>
                            <form id="update-<?= $rowId ?>" method="POST" class="inline-form">
                                <input type="hidden" name="action" value="update">
                                <input type="hidden" name="id" value="<?= $rowId ?>">
                            </form>
                            <input form="update-<?= $rowId ?>" type="text" name="name" value="<?= htmlspecialchars($row["name"]) ?>" required maxlength="30">
                        </td>
                        <td>
                            <input form="update-<?= $rowId ?>" type="number" name="marks" value="<?= (int) $row["marks"] ?>" required min="0" max="100" style="width: 70px;">
                        </td>
                        <td>
                            <button form="update-<?= $rowId ?>" type="submit">Update</button>
                            <form method="POST" class="inline-form">
                                <input type="hidden" name="action" value="delete">
                                <input type="hidden" name="id" value="<?= $rowId ?>">
                                <button type="submit">Delete</button>
                            </form>
                        </td>
                    </tr>
                <?php endforeach; ?>
            <?php endif; ?>
        </tbody>
    </table>
</body>
</html>
