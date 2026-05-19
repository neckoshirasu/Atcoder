# 最初に書かれた整数
X = int(input())
# クエリの数
Q = int(input())

points = []
for i in range(0, Q):
    A, B = map(int, input().split())
    points.append()
    print("nyaaaaa")
    print(A,B)
    if(A < X and B < X):
        X = max(A,B)
    elif(X < A and X < B):
        X = min(A,B)    
    print("X = ",X)

# これだと連続だと上手く言うように見えるけどまじの飛ぶとびの値だと厳しい

