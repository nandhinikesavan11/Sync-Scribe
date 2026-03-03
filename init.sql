-- Connect to collab_doc database
CREATE TABLE IF NOT EXISTS documents (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    title VARCHAR(255) NOT NULL,
    current_content TEXT, -- The "Latest Truth"
    version INT DEFAULT 0, -- Increments with every snapshot
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- For Operational Transformation (OT) History
CREATE TABLE IF NOT EXISTS edit_history (
    id BIGSERIAL PRIMARY KEY,
    document_id UUID REFERENCES documents(id),
    user_id UUID,
    operation JSONB NOT NULL, -- The Delta: { "op": "insert", "pos": 12, "char": "A" }
    version INT NOT NULL,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- For Assets (Images/PDFs) stored in MinIO
CREATE TABLE IF NOT EXISTS assets (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    document_id UUID REFERENCES documents(id),
    file_name VARCHAR(255),
    minio_url TEXT,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);