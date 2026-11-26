// db.js - generic CRUD
const DB = {
  get(key){ return JSON.parse(localStorage.getItem(key) || "[]") },
  set(key, data){ localStorage.setItem(key, JSON.stringify(data)) }
}

// students.js - Add student
function addStudent(student){
  const list = DB.get("students");
  student.id = Date.now();
  list.push(student);
  DB.set("students", list);
  renderStudents();
}

// attendance.js - Attendance %
function attendancePercent(courseId){
  const rows = DB.get("attendance").filter(a => a.courseId === courseId);
  if(!rows.length) return 0;
  const present = rows.filter(a => a.status === "Present").length;
  return Math.round((present / rows.length) * 100);
}

// library.js - Issue / Return
function toggleBook(bookId){
  const books = DB.get("books");
  const b = books.find(x => x.id === bookId);
  b.available = !b.available;
  b.status = b.available ? "Available" : "Issued";
  DB.set("books", books);
  renderBooks();
}