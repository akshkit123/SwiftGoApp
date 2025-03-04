<?php

namespace App\Models;

use Illuminate\Database\Eloquent\Factories\HasFactory;
use MongoDB\Laravel\Eloquent\Model;

class subCategory extends Model
{
    use HasFactory;
    protected $connection='mongodb';
    protected $collection='tbl_subcategory';
}
