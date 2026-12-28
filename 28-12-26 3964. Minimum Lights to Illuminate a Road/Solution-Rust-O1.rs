impl Solution {
    pub fn min_lights(lights: Vec<i32>) -> i32 {
        let n = lights.len();
        let mut diff = vec![0_i32; n + 1];

        for (i, &v) in lights.iter().enumerate() {
            if v > 0 {
                let left = 0.max(i as i32 - v) as usize;
                let right = n.min(i + v as usize + 1);

                diff[left] += 1;
                diff[right] -= 1;
            }
        }

        diff[n] += 1;

        let mut is_lit = 0_i32;
        let mut seg_len = 0_i32;
        let mut ans = 0_i32;

        for d in diff {
            is_lit += d;

            if is_lit > 0 {
                ans += (seg_len + 2) / 3;
                seg_len = 0;
            } else {
                seg_len += 1;
            }
        }

        ans
    }
}
