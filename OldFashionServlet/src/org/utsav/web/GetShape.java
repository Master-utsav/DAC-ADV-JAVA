package org.utsav.web;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class GetShape extends HttpServlet{

	/**
	 * 
	 */
	private static final long serialVersionUID = -3196463622104097185L;
	
	@Override
	public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
		
		response.setContentType("text/html; charset=UTF-8");
		response.setCharacterEncoding("UTF-8");
		
		PrintWriter out = response.getWriter();
		
		
		String html = """
				<!DOCTYPE html>
<html lang="en" class="dark">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Types of Shapes — Vercel Theme</title>
    <!-- Tailwind CSS -->
    <script src="https://cdn.tailwindcss.com"></script>
    <!-- Google Fonts: Inter & JetBrains Mono -->
    <link rel="preconnect" href="https://fonts.googleapis.com">
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;500;600;700&family=JetBrains+Mono:wght@400;500&display=swap" rel="stylesheet">
    
    <script>
        tailwind.config = {
            darkMode: 'class',
            theme: {
                extend: {
                    fontFamily: {
                        sans: ['Inter', 'system-ui', '-apple-system', 'sans-serif'],
                        mono: ['JetBrains Mono', 'ui-monospace', 'SFMono-Regular', 'monospace'],
                    }
                }
            }
        }
    </script>

    <style>
        /* Geist / Vercel Design System Variables */
        :root {
            --bg-page: #ffffff;
            --bg-surface: #fafafa;
            --bg-stage: #f4f4f5;
            --border-subtle: #eaeaea;
            --border-hover: #a1a1aa;
            --text-primary: #171717;
            --text-secondary: #666666;
            --dot-color: rgba(0, 0, 0, 0.08);
            --shape-stroke: #171717;
            --shape-fill: rgba(23, 23, 23, 0.04);
            --shape-fill-hover: rgba(23, 23, 23, 0.09);
        }

        html.dark {
            --bg-page: #000000;
            --bg-surface: #0a0a0a;
            --bg-stage: #111111;
            --border-subtle: #262626;
            --border-hover: #555555;
            --text-primary: #ededed;
            --text-secondary: #888888;
            --dot-color: rgba(255, 255, 255, 0.11);
            --shape-stroke: #ededed;
            --shape-fill: rgba(255, 255, 255, 0.03);
            --shape-fill-hover: rgba(255, 255, 255, 0.08);
        }

        body {
            background-color: var(--bg-page);
            color: var(--text-primary);
            font-family: 'Inter', system-ui, -apple-system, sans-serif;
            background-image: radial-gradient(var(--dot-color) 1px, transparent 1px);
            background-size: 24px 24px;
            transition: background-color 0.2s ease, color 0.2s ease;
            -webkit-font-smoothing: antialiased;
            -moz-osx-font-smoothing: grayscale;
        }

        /* Crisp Hairline Surfaces */
        .geist-card {
            background-color: var(--bg-surface);
            border: 1px solid var(--border-subtle);
            transition: border-color 0.18s ease, transform 0.18s ease;
        }

        .geist-card:hover {
            border-color: var(--border-hover);
        }

        .geist-stage {
            background-color: var(--bg-stage);
            border-bottom: 1px solid var(--border-subtle);
        }

        /* Shape SVG Styling & Hover Micro-interaction */
        .shape-svg {
            stroke: var(--shape-stroke);
            fill: var(--shape-fill);
            stroke-width: 1.5;
            stroke-linejoin: round;
            stroke-linecap: round;
            transition: transform 0.25s cubic-bezier(0.16, 1, 0.3, 1), fill 0.2s ease, stroke-width 0.2s ease;
        }

        .geist-card:hover .shape-svg {
            transform: scale(1.08);
            fill: var(--shape-fill-hover);
            stroke-width: 1.75;
        }

        /* Active Tab Styling */
        .filter-tab {
            color: var(--text-secondary);
            border: 1px solid transparent;
            transition: all 0.15s ease;
        }

        .filter-tab:hover {
            color: var(--text-primary);
        }

        .filter-tab.active {
            color: var(--text-primary);
            background-color: var(--bg-surface);
            border-color: var(--border-subtle);
        }
    </style>
</head>
<body class="min-h-screen flex flex-col selection:bg-neutral-500/30">

    <!-- Minimal Sticky Header -->
    <header class="sticky top-0 z-30 backdrop-blur-md border-b border-[var(--border-subtle)] bg-[var(--bg-page)]/80">
        <div class="max-w-5xl mx-auto px-4 sm:px-6 h-14 flex items-center justify-between">
            <!-- Brand: Geometric Triangle + Title -->
            <div class="flex items-center gap-2.5">
                <svg class="w-4 h-4 fill-[var(--text-primary)]" viewBox="0 0 76 65" aria-hidden="true">
                    <path d="M37.5274 0L75.0548 65H0L37.5274 0Z" />
                </svg>
                <span class="text-sm font-semibold tracking-tight text-[var(--text-primary)]">Shapes</span>
                <span class="hidden sm:inline-block text-xs font-mono text-[var(--text-secondary)] border border-[var(--border-subtle)] rounded-md px-1.5 py-0.5 ml-1">v1.0</span>
            </div>

            <!-- Theme Toggle Button -->
            <button
                id="theme-toggle"
                type="button"
                aria-label="Toggle Dark and Light Mode"
                class="flex items-center gap-2 px-3 py-1.5 rounded-lg text-xs font-medium border border-[var(--border-subtle)] bg-[var(--bg-surface)] text-[var(--text-secondary)] hover:text-[var(--text-primary)] hover:border-[var(--border-hover)] transition-colors cursor-pointer"
            >
                <!-- Sun Icon (shown in Dark mode) -->
                <svg id="icon-sun" class="w-3.5 h-3.5 block" fill="none" viewBox="0 0 24 24" stroke="currentColor" stroke-width="1.75">
                    <circle cx="12" cy="12" r="4"></circle>
                    <path d="M12 2v2m0 16v2M4.93 4.93l1.41 1.41m11.32 11.32l1.41 1.41M2 12h2m16 0h2M6.34 17.66l-1.41 1.41M19.07 4.93l-1.41 1.41"></path>
                </svg>
                <!-- Moon Icon (shown in Light mode) -->
                <svg id="icon-moon" class="w-3.5 h-3.5 hidden" fill="none" viewBox="0 0 24 24" stroke="currentColor" stroke-width="1.75">
                    <path d="M21 12.79A9 9 0 1 1 11.21 3 7 7 0 0 0 21 12.79z"></path>
                </svg>
                <span id="theme-label">Light</span>
            </button>
        </div>
    </header>

    <!-- Main Content -->
    <main class="flex-1 max-w-5xl w-full mx-auto px-4 sm:px-6 py-12 sm:py-16">
        
        <!-- Hero Section -->
        <section class="mb-10">
            <h1 class="text-3xl sm:text-4xl font-semibold tracking-tight text-[var(--text-primary)] mb-3">
                Types of Shapes
            </h1>
            <p class="text-sm sm:text-base text-[var(--text-secondary)] max-w-xl leading-relaxed">
                A minimalist reference of fundamental 2D geometric primitives with pure CSS snippets and mathematical properties.
            </p>
        </section>

        <!-- Minimalist Filter Tabs -->
        <section class="mb-8 flex flex-wrap items-center justify-between gap-4 border-b border-[var(--border-subtle)] pb-4">
            <div class="flex flex-wrap items-center gap-1.5" role="tablist" aria-label="Shape Categories">
                <button data-filter="All" class="filter-tab active px-3 py-1.5 rounded-lg text-xs sm:text-sm font-medium cursor-pointer" role="tab" aria-selected="true">
                    All
                </button>
                <button data-filter="Polygons" class="filter-tab px-3 py-1.5 rounded-lg text-xs sm:text-sm font-medium cursor-pointer" role="tab" aria-selected="false">
                    Polygons
                </button>
                <button data-filter="Curved" class="filter-tab px-3 py-1.5 rounded-lg text-xs sm:text-sm font-medium cursor-pointer" role="tab" aria-selected="false">
                    Curved
                </button>
                <button data-filter="Quadrilaterals" class="filter-tab px-3 py-1.5 rounded-lg text-xs sm:text-sm font-medium cursor-pointer" role="tab" aria-selected="false">
                    Quadrilaterals
                </button>
            </div>
            <div class="text-xs font-mono text-[var(--text-secondary)]">
                <span id="shape-count">12</span> primitives
            </div>
        </section>

        <!-- Responsive Grid of Shape Cards -->
        <section id="shapes-grid" class="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-3 gap-5">
            <!-- Cards are dynamically rendered here via JavaScript -->
        </section>

    </main>

    <!-- Minimal Footer -->
    <footer class="border-t border-[var(--border-subtle)] mt-auto">
        <div class="max-w-5xl mx-auto px-4 sm:px-6 py-6 flex flex-col sm:flex-row items-center justify-between gap-2 text-xs text-[var(--text-secondary)]">
            <span class="font-mono">GEOMETRY // PRIMITIVES</span>
            <span>Click "Copy CSS" on any card to copy its pure CSS snippet.</span>
        </div>
    </footer>

    <script>
        // 1. Shape Data Catalog (12 Geometric Primitives)
        const shapes = [
            {
                id: 'circle',
                name: 'Circle',
                category: 'Curved',
                meta: 'Radius: r · 2πr',
                svg: `<circle cx="50" cy="50" r="34" />`,
                css: `.circle {\n  width: 100px;\n  height: 100px;\n  border-radius: 50%;\n}`
            },
            {
                id: 'oval',
                name: 'Oval / Ellipse',
                category: 'Curved',
                meta: 'Axes: a, b · πab',
                svg: `<ellipse cx="50" cy="50" rx="40" ry="26" />`,
                css: `.oval {\n  width: 140px;\n  height: 90px;\n  border-radius: 50%;\n}`
            },
            {
                id: 'triangle',
                name: 'Triangle',
                category: 'Polygons',
                meta: 'Sides: 3 · 180°',
                svg: `<polygon points="50,16 86,80 14,80" />`,
                css: `.triangle {\n  width: 100px;\n  height: 86px;\n  clip-path: polygon(50% 0%, 0% 100%, 100% 100%);\n}`
            },
            {
                id: 'square',
                name: 'Square',
                category: 'Quadrilaterals',
                meta: 'Sides: 4 · 360°',
                svg: `<rect x="20" y="20" width="60" height="60" rx="1" />`,
                css: `.square {\n  width: 100px;\n  height: 100px;\n}`
            },
            {
                id: 'rectangle',
                name: 'Rectangle',
                category: 'Quadrilaterals',
                meta: 'Sides: 4 · w × h',
                svg: `<rect x="12" y="26" width="76" height="48" rx="1" />`,
                css: `.rectangle {\n  width: 140px;\n  height: 88px;\n}`
            },
            {
                id: 'rhombus',
                name: 'Rhombus',
                category: 'Quadrilaterals',
                meta: 'Sides: 4 · ½(d₁d₂)',
                svg: `<polygon points="50,12 86,50 50,88 14,50" />`,
                css: `.rhombus {\n  width: 100px;\n  height: 100px;\n  clip-path: polygon(50% 0%, 100% 50%, 50% 100%, 0% 50%);\n}`
            },
            {
                id: 'parallelogram',
                name: 'Parallelogram',
                category: 'Quadrilaterals',
                meta: 'Sides: 4 · b × h',
                svg: `<polygon points="28,26 88,26 72,74 12,74" />`,
                css: `.parallelogram {\n  width: 130px;\n  height: 80px;\n  transform: skew(-20deg);\n}`
            },
            {
                id: 'trapezoid',
                name: 'Trapezoid',
                category: 'Quadrilaterals',
                meta: 'Sides: 4 · ½(a+b)h',
                svg: `<polygon points="28,26 72,26 88,74 12,74" />`,
                css: `.trapezoid {\n  width: 130px;\n  height: 80px;\n  clip-path: polygon(20% 0%, 80% 0%, 100% 100%, 0% 100%);\n}`
            },
            {
                id: 'pentagon',
                name: 'Pentagon',
                category: 'Polygons',
                meta: 'Sides: 5 · 540°',
                svg: `<polygon points="50,14 84,39 71,80 29,80 16,39" />`,
                css: `.pentagon {\n  width: 100px;\n  height: 100px;\n  clip-path: polygon(50% 0%, 100% 38%, 82% 100%, 18% 100%, 0% 38%);\n}`
            },
            {
                id: 'hexagon',
                name: 'Hexagon',
                category: 'Polygons',
                meta: 'Sides: 6 · 720°',
                svg: `<polygon points="50,14 81,32 81,68 50,86 19,68 19,32" />`,
                css: `.hexagon {\n  width: 100px;\n  height: 100px;\n  clip-path: polygon(50% 0%, 95% 25%, 95% 75%, 50% 100%, 5% 75%, 5% 25%);\n}`
            },
            {
                id: 'octagon',
                name: 'Octagon',
                category: 'Polygons',
                meta: 'Sides: 8 · 1080°',
                svg: `<polygon points="35,16 65,16 84,35 84,65 65,84 35,84 16,65 16,35" />`,
                css: `.octagon {\n  width: 100px;\n  height: 100px;\n  clip-path: polygon(30% 0%, 70% 0%, 100% 30%, 100% 70%, 70% 100%, 30% 100%, 0% 70%, 0% 30%);\n}`
            },
            {
                id: 'star',
                name: 'Star',
                category: 'Polygons',
                meta: 'Points: 5 · 10 edges',
                svg: `<polygon points="50,13 61,37 87,40 68,58 73,84 50,71 27,84 32,58 13,40 39,37" />`,
                css: `.star {\n  width: 100px;\n  height: 100px;\n  clip-path: polygon(50% 0%, 61% 35%, 98% 35%, 68% 57%, 79% 91%, 50% 70%, 21% 91%, 32% 57%, 2% 35%, 39% 35%);\n}`
            }
        ];

        let currentFilter = 'All';
        const gridEl = document.getElementById('shapes-grid');
        const countEl = document.getElementById('shape-count');
        const filterTabs = document.querySelectorAll('.filter-tab');

        // 2. Render Shape Cards
        function renderShapes(filter) {
            const filtered = filter === 'All'
                ? shapes
                : shapes.filter(s => s.category === filter);

            countEl.textContent = filtered.length;

            gridEl.innerHTML = filtered.map(shape => `
                <article class="geist-card rounded-xl overflow-hidden flex flex-col">
                    <!-- Preview Stage -->
                    <div class="geist-stage h-40 flex items-center justify-center p-6">
                        <svg class="shape-svg w-24 h-24" viewBox="0 0 100 100" aria-label="${shape.name}">
                            ${shape.svg}
                        </svg>
                    </div>

                    <!-- Card Body -->
                    <div class="p-4 flex flex-col gap-3 flex-1 justify-between">
                        <div>
                            <div class="flex items-center justify-between gap-2 mb-1.5">
                                <h2 class="text-sm font-medium tracking-tight text-[var(--text-primary)]">
                                    ${shape.name}
                                </h2>
                                <span class="text-[11px] font-mono px-2 py-0.5 rounded-md border border-[var(--border-subtle)] text-[var(--text-secondary)]">
                                    ${shape.category}
                                </span>
                            </div>
                            <p class="text-xs font-mono text-[var(--text-secondary)]">
                                ${shape.meta}
                            </p>
                        </div>

                        <!-- Copy CSS Action -->
                        <div class="pt-2 border-t border-[var(--border-subtle)] flex items-center justify-end">
                            <button
                                type="button"
                                onclick="copyShapeCSS('${shape.id}', this)"
                                class="inline-flex items-center gap-1.5 px-2.5 py-1.5 rounded-lg text-xs font-mono border border-[var(--border-subtle)] text-[var(--text-secondary)] hover:text-[var(--text-primary)] hover:border-[var(--border-hover)] transition-colors cursor-pointer"
                            >
                                <svg class="w-3.5 h-3.5 copy-icon" fill="none" viewBox="0 0 24 24" stroke="currentColor" stroke-width="1.75">
                                    <rect x="9" y="9" width="13" height="13" rx="2" ry="2"></rect>
                                    <path d="M5 15H4a2 2 0 0 1-2-2V4a2 2 0 0 1 2-2h9a2 2 0 0 1 2 2v1"></path>
                                </svg>
                                <span class="btn-text">Copy CSS</span>
                            </button>
                        </div>
                    </div>
                </article>
            `).join('');
        }

        // 3. Copy CSS to Clipboard (iFrame-safe using document.execCommand)
        function copyShapeCSS(shapeId, btnEl) {
            const shape = shapes.find(s => s.id === shapeId);
            if (!shape) return;

            try {
                const textarea = document.createElement('textarea');
                textarea.value = shape.css;
                textarea.setAttribute('readonly', '');
                textarea.style.position = 'fixed';
                textarea.style.opacity = '0';
                document.body.appendChild(textarea);
                textarea.select();
                document.execCommand('copy');
                document.body.removeChild(textarea);

                // Update button to "Copied" state
                const textSpan = btnEl.querySelector('.btn-text');
                const iconSvg = btnEl.querySelector('.copy-icon');

                textSpan.textContent = 'Copied';
                btnEl.style.color = 'var(--text-primary)';
                btnEl.style.borderColor = 'var(--border-hover)';
                iconSvg.innerHTML = `<polyline points="20 6 9 17 4 12"></polyline>`;

                clearTimeout(btnEl._copyTimer);
                btnEl._copyTimer = setTimeout(() => {
                    textSpan.textContent = 'Copy CSS';
                    btnEl.style.color = '';
                    btnEl.style.borderColor = '';
                    iconSvg.innerHTML = `
                        <rect x="9" y="9" width="13" height="13" rx="2" ry="2"></rect>
                        <path d="M5 15H4a2 2 0 0 1-2-2V4a2 2 0 0 1 2-2h9a2 2 0 0 1 2 2v1"></path>
                    `;
                }, 1800);
            } catch (err) {
                console.error('Copy failed:', err);
            }
        }

        // 4. Filter Tab Interactions
        filterTabs.forEach(tab => {
            tab.addEventListener('click', () => {
                const selected = tab.getAttribute('data-filter');
                if (selected === currentFilter) return;

                currentFilter = selected;
                filterTabs.forEach(t => {
                    const isActive = t.getAttribute('data-filter') === currentFilter;
                    t.classList.toggle('active', isActive);
                    t.setAttribute('aria-selected', isActive ? 'true' : 'false');
                });

                renderShapes(currentFilter);
            });
        });

        // 5. Dark / Light Theme Toggle
        const themeToggleBtn = document.getElementById('theme-toggle');
        const iconSun = document.getElementById('icon-sun');
        const iconMoon = document.getElementById('icon-moon');
        const themeLabel = document.getElementById('theme-label');

        themeToggleBtn.addEventListener('click', () => {
            const htmlEl = document.documentElement;
            const isDark = htmlEl.classList.toggle('dark');

            if (isDark) {
                iconSun.classList.remove('hidden');
                iconSun.classList.add('block');
                iconMoon.classList.add('hidden');
                iconMoon.classList.remove('block');
                themeLabel.textContent = 'Light';
            } else {
                iconSun.classList.add('hidden');
                iconSun.classList.remove('block');
                iconMoon.classList.remove('hidden');
                iconMoon.classList.add('block');
                themeLabel.textContent = 'Dark';
            }
        });

        // Initial Render
        renderShapes('All');
    </script>
</body>
</html>
				""";
		
		
		out.write(html);
	}

}
