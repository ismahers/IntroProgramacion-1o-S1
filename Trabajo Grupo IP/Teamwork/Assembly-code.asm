.386
.model flat, C

.code

; Complete the procedure
IsValidAssembly PROC

push ebp
mov ebp, esp

push ebx
push ecx
push edx

mov eax, 0

mov ebx, [ebp+8]
mov ecx, [ebp+12]
mov edx, [ebp+16]

and ebx, 0000007fh
cmp ebx, 108
ja condicion2
jmp siguiente

condicion2:

and ecx, 00000080h
shr ecx, 7
and edx, 00000008h
shr edx, 3
cmp ecx, edx
je consecuente
jmp siguiente

consecuente:

mov eax, 1

siguiente:

pop ebx
pop ecx
pop edx

pop ebp

ret

IsValidAssembly ENDP

END