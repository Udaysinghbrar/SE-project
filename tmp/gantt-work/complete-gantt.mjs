import { FileBlob, SpreadsheetFile } from "@oai/artifact-tool";
import fs from "node:fs/promises";

const source = await FileBlob.load("docs/gantt.xlsx");
const workbook = await SpreadsheetFile.importXlsx(source);
const sheet = workbook.worksheets.getItem("StitchPerfect Gantt");
sheet.showGridLines = false;

const navy = "#5A5A5A";
const weekColors = ["#B7DEE8", "#F2DCDB", "#D8E4BC", "#CCC0DA", "#B7DEE8", "#D9D9D9"];
const complete = "#A6A6A6";
const border = "#D9D9D9";

const taskGroups = [
  { title: "Week 7: Backend Foundation & Database Setup", start: "2026-09-14", tasks: [
    "Set up Node.js, Express and MySQL project environment",
    "Create customers, workers, users, orders and measurements schema",
    "Implement secure administrator login and role records"
  ]},
  { title: "Week 8: API Development & Frontend Integration", start: "2026-09-21", tasks: [
    "Develop customer and worker management API endpoints",
    "Implement order creation, assignment and status workflow APIs",
    "Connect browser pages to live backend services"
  ]},
  { title: "Week 9: Measurement Support & Reporting", start: "2026-09-28", tasks: [
    "Integrate measurement predictor interface and dataset support",
    "Add worker task views and ready-product reporting",
    "Create dashboard metrics and CSV export"
  ]},
  { title: "Week 10: System Testing & Refinement", start: "2026-10-05", tasks: [
    "Test authentication, customer, worker and order workflows",
    "Validate database operations and workflow status changes",
    "Fix interface issues and refine responsive behavior"
  ]},
  { title: "Week 11: Documentation & UML Diagrams", start: "2026-10-12", tasks: [
    "Prepare use case, activity, class and data-flow diagrams",
    "Prepare collaboration and deployment diagrams",
    "Write project report, implementation details and test cases"
  ]},
  { title: "Week 12: Final Review & Submission", start: "2026-10-19", tasks: [
    "Conduct final functional review and code cleanup",
    "Complete Gantt chart and final project documentation",
    "Prepare final report and project submission package"
  ]}
];

function utcDate(iso) { return new Date(`${iso}T00:00:00Z`); }
function dateAdd(date, days) { const result = new Date(date); result.setUTCDate(result.getUTCDate() + days); return result; }
function dateLabel(date) { return `${date.getUTCDate()}\n${["S","M","T","W","T","F","S"][date.getUTCDay()]}`; }
function weekLabel(date) { return `Week of ${String(date.getUTCDate()).padStart(2, "0")} ${date.toLocaleString("en-GB", {month:"short", timeZone:"UTC"})} ${date.getUTCFullYear()}`; }
function colName(n) { let s=""; while(n>0){ const r=(n-1)%26; s=String.fromCharCode(65+r)+s; n=Math.floor((n-1)/26); } return s; }

// Extend the date grid from 14 September to 25 October 2026.
const timelineStartColumn = 50; // AX
const timelineEndColumn = 91;   // CM, exclusive
const timelineStart = utcDate("2026-09-14");
for (let c = timelineStartColumn; c < timelineEndColumn; c++) {
  const letter = colName(c);
  const date = dateAdd(timelineStart, c - timelineStartColumn);
  const day = sheet.getRange(`${letter}8`);
  day.values = [[dateLabel(date)]];
  day.format.fill = navy;
  day.format.font = { color: "#FFFFFF", bold: true, size: 9 };
  day.format.horizontalAlignment = "center";
  day.format.verticalAlignment = "center";
  day.format.wrapText = true;
  day.format.columnWidth = 4.4;
  day.format.borders = { preset: "all", style: "thin", color: border };
}

for (let w = 0; w < 6; w++) {
  const first = timelineStartColumn + (w * 7);
  const startLetter = colName(first);
  const endLetter = colName(first + 6);
  const range = sheet.getRange(`${startLetter}7:${endLetter}7`);
  range.merge();
  range.values = [[weekLabel(dateAdd(timelineStart, w * 7))]];
  range.format.fill = "#D9E2F3";
  range.format.font = { color: "#1F1F1F", bold: true, size: 10 };
  range.format.horizontalAlignment = "center";
  range.format.verticalAlignment = "center";
  range.format.borders = { preset: "all", style: "thin", color: border };
}

sheet.getRange("I4").values = [[utcDate("2026-10-25")]];
sheet.getRange("I4").format.numberFormat = "d/m/yy";

let row = 34;
for (let g = 0; g < taskGroups.length; g++, row += 4) {
  const group = taskGroups[g];
  const groupRange = sheet.getRange(`B${row}:CM${row}`);
  groupRange.merge();
  groupRange.values = [[group.title]];
  groupRange.format.fill = weekColors[g];
  groupRange.format.font = { color: "#1F1F1F", bold: true, size: 10 };
  groupRange.format.verticalAlignment = "center";
  groupRange.format.rowHeight = 20;

  const start = utcDate(group.start);
  const end = dateAdd(start, 6);
  group.tasks.forEach((task, index) => {
    const r = row + 1 + index;
    sheet.getRange(`B${r}:G${r}`).values = [[task, "Uday Singh", 1, start, end, null]];
    sheet.getRange(`G${r}`).formulas = [[`=IF(OR(E${r}="",F${r}=""),"",F${r}-E${r}+1)`]];
    const detail = sheet.getRange(`B${r}:CM${r}`);
    detail.format.font = { color: "#262626", size: 10 };
    detail.format.verticalAlignment = "center";
    detail.format.rowHeight = 20;
    detail.format.borders = { insideHorizontal: { style: "thin", color: border }, bottom: { style: "thin", color: border } };
    sheet.getRange(`D${r}`).format.numberFormat = "0%";
    sheet.getRange(`E${r}:F${r}`).format.numberFormat = "d/m/yy";
    sheet.getRange(`D${r}:G${r}`).format.horizontalAlignment = "center";
    for (let c = 8; c < timelineEndColumn; c++) {
      const letter = colName(c);
      const cell = sheet.getRange(`${letter}${r}`);
      cell.format.borders = { preset: "all", style: "thin", color: "#E7E7E7" };
      cell.format.fill = (c >= timelineStartColumn + (g * 7) && c < timelineStartColumn + ((g + 1) * 7)) ? complete : "#FFFFFF";
    }
  });
}

sheet.getRange("B34:B57").format.wrapText = true;
sheet.getRange("B10:B57").format.columnWidth = 54;
sheet.getRange("C10:C57").format.columnWidth = 22;
sheet.getRange("D10:G57").format.columnWidth = 14;
sheet.getRange("B2:CM57").format.verticalAlignment = "center";
sheet.freezePanes.freezeRows(8);
sheet.freezePanes.freezeColumns(7);
await workbook.recalculate();

const outputDir = "outputs/stitchperfect-final";
await fs.mkdir(outputDir, { recursive: true });
const output = await SpreadsheetFile.exportXlsx(workbook);
await output.save(`${outputDir}/stitchperfect-complete-gantt.xlsx`);
const preview = await workbook.render({ sheetName: "StitchPerfect Gantt", range: "B2:CM57", scale: 0.7, format: "png" });
await fs.writeFile("tmp/gantt-work/completed-gantt.png", new Uint8Array(await preview.arrayBuffer()));
console.log((await workbook.inspect({ kind: "table", range: "'StitchPerfect Gantt'!B31:CM57", include: "values,formulas", tableMaxRows: 30, tableMaxCols: 95, maxChars: 20000 })).ndjson);
