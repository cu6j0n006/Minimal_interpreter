n = 10
a = 0
b = 1
i = 0
while i < n :
    print(a)
    tmp = a
    a = b
    b = tmp + b
    i = i + 1
