from z3 import Solver, Real, unsat

def run(solver, outputs) -> dict[str, str]:
    if solver.check() == unsat:
        return {}

    model = solver.model()
    dump = {}

    for expr in outputs:
        dump[repr(expr)] = repr(model.eval(expr))

    return dump

solver = Solver()
vs = dict()

def vx(s):
    if s not in vs:
        vs[s] = [Real(f"x{s}"), Real(f"y{s}")]
    return vs[s][0]

def vy(s):
    if s not in vs:
        vs[s] = [Real(f"x{s}"), Real(f"y{s}")]
    return vs[s][1]

# ----------------------------------------------------------------

# CUT_HERE

# ----------------------------------------------------------------

result = run(solver, [vx("X"), vy("X")])
print(f"{result['xX']},{result['yX']}")
