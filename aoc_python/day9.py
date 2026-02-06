def parse_line(line):
    return tuple(map(int, line.split(',')))

points = list(map(parse_line, open("day9.txt").read().splitlines()))
N = len(points)
edges = []
for i in range(N):
    for j in range(i + 1, N):
        p1 = points[i]
        p2 = points[j]
        dist_sq = abs(p1[0]-p2[0] + 1) * abs(p1[1]-p2[1] + 1)
        edges.append((dist_sq, i, j))
edges.sort(reverse=True)
print(N)
print(edges[0])
print(len(edges))