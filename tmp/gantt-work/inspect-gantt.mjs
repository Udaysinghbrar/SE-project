import { FileBlob, SpreadsheetFile } from "@oai/artifact-tool";
import fs from "node:fs/promises";

const input = await FileBlob.load("docs/gantt.xlsx");
const workbook = await SpreadsheetFile.importXlsx(input);
const sheet = workbook.worksheets.getItem("StitchPerfect Gantt");
console.log((await workbook.inspect({ kind: "table", range: "'StitchPerfect Gantt'!B2:AW33", include: "values,formulas", tableMaxRows: 40, tableMaxCols: 55, maxChars: 25000 })).ndjson);
const image = await workbook.render({ sheetName: "StitchPerfect Gantt", range: "B2:AW33", scale: 1.25, format: "png" });
await fs.writeFile("tmp/gantt-work/original-gantt.png", new Uint8Array(await image.arrayBuffer()));
