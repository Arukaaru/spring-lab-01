#!/usr/bin/env python3
from pathlib import Path
import re

names = [
    ("mvc-platform", "MVC, platform threads (Tomcat 10)"),
    ("mvc-virtual", "MVC, virtual threads"),
    ("webflux-delay", "WebFlux, Mono.delay"),
    ("webflux-blocking", "WebFlux, Thread.sleep on event loop"),
    ("webflux-fixed", "WebFlux, boundedElastic fix"),
]
print("| Configuration | Concurrency | req/s | p50 ms | p99 ms | Errors |")
print("|---|---:|---:|---:|---:|---:|")
for key, title in names:
    path = Path(f"docs/lab13-results/{key}.txt")
    if not path.exists():
        print(f"| {title} | 150 | NOT RUN | NOT RUN | NOT RUN | NOT RUN |")
        continue
    t = path.read_text(errors='replace')
    def get(pattern):
        m = re.search(pattern, t, re.M)
        return m.group(1) if m else "CHECK OUTPUT"
    rate=get(r"Requests per second:\s*([\d.]+)")
    errors=get(r"Failed requests:\s*(\d+)")
    p50=get(r"^\s*50%\s+(\d+)")
    p99=get(r"^\s*99%\s+(\d+)")
    print(f"| {title} | 150 | {rate} | {p50} | {p99} | {errors} |")
