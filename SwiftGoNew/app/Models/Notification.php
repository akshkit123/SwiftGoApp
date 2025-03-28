<?php

namespace App\Models;

use Illuminate\Database\Eloquent\Factories\HasFactory;
use MongoDB\Laravel\Eloquent\Model;

class Notification extends Model
{
    use HasFactory;
    protected $connection = 'mongodb';
    protected $collection = 'notifications';
    protected $fillable = [
        'admin_id', 'message', 'type', 'status', 'created_at'
    ];
}
