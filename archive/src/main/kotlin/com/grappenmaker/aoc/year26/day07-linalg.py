from sys import stdin

lines = [line.strip() for line in stdin.readlines()]
vs = set()

for line in lines:
    parts = line.split(" ")
    name = parts[0]
    vs.add(name)

    if "is between" in line:
        f, s = parts[3], parts[5]
        vs.add(f)
        vs.add(s)

    if "from" in line:
        f = parts[-1]
        vs.add(f)


vs = list(vs)
index = {v: i for i, v in enumerate(vs)}

def xv(k: str):
    return index[k] * 2

def yv(k: str):
    return index[k] * 2 + 1

A = []
b = []

def setup_between(n: str, f: str, s: str, vfunc):
    row = [0 for _ in range(len(vs) * 2)]
    row[vfunc(f)] = -1
    row[vfunc(s)] = -1
    row[vfunc(n)] = 2

    A.append(row)
    b.append(0)

def setup_from(n: str, f: str, bias: int, vfunc):    
    row = [0 for _ in range(len(vs) * 2)]
    row[vfunc(f)] = -1
    row[vfunc(n)] = 1

    A.append(row)
    b.append(bias)

def setup_at(n: str, v: int, vfunc):
    row = [0 for _ in range(len(vs) * 2)]
    row[vfunc(n)] = 1

    A.append(row)
    b.append(v)

for line in lines:
    parts = line.split(" ")
    name = parts[0]

    if "is between" in line:
        f, s = parts[3], parts[5]
        setup_between(name, f, s, xv)
        setup_between(name, f, s, yv)

    if "from" in line:
        f = parts[-1]
        bx, by = list(map(int, parts[2].split(",")))
        setup_from(name, f, bx, xv)
        setup_from(name, f, by, yv)
    
    if "at" in line:
        x, y = list(map(int, parts[-1].split(",")))
        setup_at(name, x, xv)
        setup_at(name, y, yv)

# use your favorite solver here
import sympy as sp

A = sp.Matrix(A)
B = sp.Matrix(b)

augmented = A.row_join(B)
rref_matrix, pivots = augmented.rref()

px = pivots.index(xv('X'))
py = pivots.index(yv('X'))
print(rref_matrix.row(px).col(len(vs) * 2), rref_matrix.row(py).col(len(vs) * 2), sep=',')
