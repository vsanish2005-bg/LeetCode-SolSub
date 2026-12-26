impl Solution {
    pub fn toggle_light_bulbs(bulbs: Vec<i32>) -> Vec<i32> {
        let mut state = vec![0; 101];

        for bulb in bulbs {
            state[bulb as usize] ^= 1;
        }

        let mut result = Vec::new();
        for bulb in 1..=100 {
            if state[bulb] == 1 {
                result.push(bulb as i32);
            }
        }

        result
    }
}
