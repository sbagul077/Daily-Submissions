class Solution:
    def evalRPN(self, tokens: list[str]) -> int:
        if tokens is None or len(tokens) == 0:
            return 0

        st = []

        for i in range(len(tokens)):
            curr = tokens[i]
            if curr == "+":
                first = st.pop()
                second = st.pop()
                st.append(second + first)
            elif curr == "-":
                first = st.pop()
                second = st.pop()
                st.append(second - first)
            elif curr == "*":
                first = st.pop()
                second = st.pop()
                st.append(second * first)
            elif curr == "/":
                first = st.pop()
                second = st.pop()
                # print(first, second)
                st.append(int(second / first))
            else:
                st.append(int(curr))
            # print(st)
        
        return st[-1]