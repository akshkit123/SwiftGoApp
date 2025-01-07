<?php

namespace App\Models;

use Illuminate\Database\Eloquent\Factories\HasFactory;
use Illuminate\Notifications\Notifiable;
use MongoDB\Laravel\Eloquent\Model;

class Admin extends Model
{
    use HasFactory;
    use Notifiable;

    protected $connection='mongodb';
    protected $collection='admins';

    protected $fillable = [
        'fname', 'lname', 'role', 'profileimg', 'email', 'password', 'securityque_type', 'securityans_type'
    ];
}
?>