impl Solution {
    pub fn resulting_string(s: String) -> String {
        let mut stack: Vec<u8> = Vec::new();

        for current in s.bytes() {
            if let Some(&top) = stack.last() {
                let diff = current.abs_diff(top);

                if diff == 1 || diff == 25 {
                    stack.pop();
                    continue;
                }
            }

            stack.push(current);
        }

        String::from_utf8(stack).unwrap()
    }
}
