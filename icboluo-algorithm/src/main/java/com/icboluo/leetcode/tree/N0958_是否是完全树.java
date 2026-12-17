package com.icboluo.leetcode.tree;

import com.icboluo.common.TreeNode;

import java.util.LinkedList;
import java.util.Queue;

class N0958_是否是完全树 {
    // 层序遍历：一旦遇到空节点，后续就不能再出现非空节点
    public boolean isCompleteTree(TreeNode root) {
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        // 第一部分：层序遍历，遇到第一个 null 就停
        while (!queue.isEmpty()) {
            TreeNode node = queue.poll();
            if (node == null) break;
            queue.offer(node.left);
            queue.offer(node.right);
        }
        // 第二部分：剩余节点必须全部是 null
        while (!queue.isEmpty()) {
            if (queue.poll() != null) return false;
        }
        return true;
    }

    // 思路同原写法：队列中不放 null，层序遍历到第一个"孩子不全"的节点后，
    // 队列中剩余的节点必须全部是叶子节点
    public boolean isCompleteTree3(TreeNode root) {
        if (root == null) return true;
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        // 第一阶段：正常层序遍历，直到遇到第一个孩子不全的节点
        while (!queue.isEmpty()) {
            TreeNode node = queue.poll();
            if (node.left == null && node.right == null) {
                // 左右都空，后续节点必须全是叶子
                break;
            } else if (node.left == null) {
                // 左空右不空，直接不是完全二叉树
                return false;
            } else if (node.right == null) {
                // 左在右空：左孩子入队，交给第二阶段校验为叶子
                queue.offer(node.left);
                break;
            } else {
                // 左右都在，继续层序
                queue.offer(node.left);
                queue.offer(node.right);
            }
        }
        // 第二阶段：剩余节点必须全部是叶子
        while (!queue.isEmpty()) {
            TreeNode node = queue.poll();
            if (node.left != null || node.right != null) {
                return false;
            }
        }
        return true;
    }

    // TODO 不是完全理解
    public boolean isCompleteTree1(TreeNode root) {
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        while (queue.peek() != null) {
            TreeNode poll = queue.poll();
            if (poll.left == null) {
                if (poll.right != null) {
                    return false;
                }
                break;
            }
            queue.offer(poll.left);
            if (poll.right == null) {
                break;
            } else {
                queue.offer(poll.right);
            }
        }
        // 对最后一层做判断
        while (!queue.isEmpty()) {
            TreeNode poll = queue.poll();
            if (poll.left != null || poll.right != null) {
                return false;
            }
        }
        return true;
    }

    // optimize
    public boolean isCompleteTree2(TreeNode root) {
        int count = root.count();
        return help(root, 1, count);
    }

    // 完全二叉树的判断，这个是一个遍历的过程
    private boolean help(TreeNode root, int idx, int count) {
        if (root == null) {
            return true;
        }
        if (idx > count) {
            return false;
        }
        return help(root.left, 2 * idx, count) && help(root.right, 2 * idx + 1, count);
    }
}
