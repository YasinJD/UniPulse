INSERT INTO appeals (
    message,
    category,
    priority,
    status,
    building,
    responsible_department,
    created_at
)
VALUES
(
    'В корпусе B не работает Wi-Fi на третьем этаже',
    'Сеть и интернет',
    'HIGH',
    'OPEN',
    'Корпус B',
    'IT-отдел',
    NOW() - INTERVAL '15 minutes'
),
(
    'Не могу подключиться к университетской сети, корпус B',
    'Сеть и интернет',
    'HIGH',
    'OPEN',
    'Корпус B',
    'IT-отдел',
    NOW() - INTERVAL '10 minutes'
),
(
    'В аудитории 204 не работает проектор',
    'Оборудование',
    'MEDIUM',
    'IN_PROGRESS',
    'Корпус A',
    'Технический отдел',
    NOW() - INTERVAL '1 hour'
);
