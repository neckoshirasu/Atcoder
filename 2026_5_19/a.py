# input()の戻り値はstr
S = input()
N = int(input())

# print(S)
# print(N)
print(S[N:len(S) - N])