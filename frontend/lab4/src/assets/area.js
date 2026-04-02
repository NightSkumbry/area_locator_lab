import { AreaCanvas } from "./canvas/areaCanvas.js";


const shapes = [
    {
        color: "red",
        parts: [
            {
                type: "rectangle",
                params: [
                    0,    0,
                    1, 1
                ]
            }
        ]
    },
    {
        color: "red",
        parts: [
            {
                type: "triangle",
                params: [
                    0,    0,
                    0, -0.5,
                    1,    0
                ]
            }
        ]
    },
    {
        color: "red",
        startPoint: [0, 0],
        parts: [
            {
                type: "arc",
                params: [
                    0,   0,
                    0.5,
                    Math.PI,  3 * Math.PI/2
                ]
            }
        ]
    }
];
const borders = [
    {
        color: "red",
        startPoint: [0, 0],
        closed: true,
        parts: [
            {
                type: "line",
                params: [1, 0]
            },
            {
                type: "line",
                params: [1, 1]
            },
            {
                type: "line",
                params: [0, 1]
            },
            {
                type: "line",
                params: [0, 0]
            },
            {
                type: "line",
                params: [-1, 0]
            },
            {
                type: "arc",
                params: [
                    0,   0,
                    0.5,
                    Math.PI, 3 * Math.PI/2
                ]
            },
            {
                type: "line",
                params: [1, 0]
            }
        ]
    }
]

let areaCanvas = null;


function showPoints(hits, r) {
    areaCanvas.drawForeground(hits.map(hit => ({
        x: hit.x,
        y: hit.y,
        maxMissR: r - (hit.hit ? 1 : 0)
    })));
}


function changeR(r) {
    areaCanvas.setR(r);
    areaCanvas.drawBackground(shapes, borders);
}


export function drawArea(hits, r) {
    console.log(r)
    changeR(Math.max(r, 0));
    showPoints(hits, Math.max(r, 0))
}


const scale = 55
export function init(bg, fg) {
    areaCanvas = new AreaCanvas(bg, fg, 600, 600, scale);
}

export function getScale() {
    return scale
}

