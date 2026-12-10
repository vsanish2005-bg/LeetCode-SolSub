use std::collections::HashMap;

impl Solution {
    pub fn array_change(
        mut nums: Vec<i32>,
        operations: Vec<Vec<i32>>
    ) -> Vec<i32> {
        let mut pos: HashMap<i32, usize> = HashMap::new();

        for (i, &num) in nums.iter().enumerate() {
            pos.insert(num, i);
        }

        for op in operations.iter() {
            let old = op[0];
            let new_val = op[1];

            let idx = *pos.get(&old).unwrap();
            nums[idx] = new_val;

            pos.remove(&old);
            pos.insert(new_val, idx);
        }

        nums
    }
}
