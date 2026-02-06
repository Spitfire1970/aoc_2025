def parse_line(line):
    return tuple(map(int, line.split(',')))

points = list(map(parse_line, open("day8.txt").read().splitlines()))
N = len(points)

edges = []
for i in range(N):
    for j in range(i + 1, N):
        p1 = points[i]
        p2 = points[j]
        dist_sq = (p1[0]-p2[0])**2 + (p1[1]-p2[1])**2 + (p1[2]-p2[2])**2
        edges.append((dist_sq, i, j))

edges.sort()

parent = list(range(N))
group_size = [1] * N

def find(i):
    if parent[i] != i:
        parent[i] = find(parent[i])
    return parent[i]
num_components = N
def union(i, j):
    global num_components
    root_i = find(i)
    root_j = find(j)
    
    if root_i != root_j:
        if group_size[root_i] < group_size[root_j]:
            root_i, root_j = root_j, root_i
        parent[root_j] = root_i
        group_size[root_i] += group_size[root_j]
        num_components -= 1
        return True
    return False

for d, i, j in edges:
    if union(i, j):
            # We successfully merged two components.
            # Check if we are done (only 1 component left)
            if num_components == 1:
                p1 = points[i]
                p2 = points[j]
                print(f"Final connection between index {i} {p1} and index {j} {p2}")
                print(f"Product of X coordinates: {p1[0] * p2[0]}")
                break
    

final_groups = []
for i in range(N):
    if parent[i] == i:
        final_groups.append(group_size[i])

print(sorted(final_groups, reverse=True))