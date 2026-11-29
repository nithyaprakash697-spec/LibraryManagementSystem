package com.library.repository;

import com.library.model.Member;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Storage for members, keyed by member ID. */
public class MemberRepository {
    private final Map<String, Member> members = new LinkedHashMap<>();

    public void save(Member member) { members.put(member.getMemberId(), member); }

    public Member findById(String memberId) { return members.get(memberId); }

    public boolean exists(String memberId) { return members.containsKey(memberId); }

    public List<Member> findAll() { return new ArrayList<>(members.values()); }
}
