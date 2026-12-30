<div class="padding-0">
 <div class="panel panel-default padding-0">
  <div class="panel-heading font-bold">ALERT</div>
  <div class="panel-body">
   <div>{{view}}</div>
   <div class="form-actions">
    <div class="row">
     <div class="col-md-12">
      <button class="btn btn-success" type="reset" ng-click="closeThisDialog('button')">
       <i class="fa fa-check"></i>
       Yes
      </button>
      <button ng-model="add" class="btn btn-danger" type="submit"  ng-click="confirm()">
       <i class="fa fa-close"></i>
       No
      </button>
     </div>
    </div>
   </div>
  </div>
 </div>
</div>