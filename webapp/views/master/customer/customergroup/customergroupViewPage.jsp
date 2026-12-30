<style>
 #checkboxLabel {
	display: inline-block;
} 

#radioButton {
	background-color: #f5f5f5;
}

#checkboxDiv {
	min-height: 200px !important;
	overflow-y: scroll;
	overflow-x: hidden;
	max-height: 300px;    
}

 .newspaper {
    -webkit-column-count: 3; /* Chrome, Safari, Opera */
    -moz-column-count: 3; /* Firefox */
    column-count: 3;
} 
</style>
<div class="wrapper-md">
   <div class="panel panel-default panel-default-form">
      <div class="panel-heading panel-heading-form font-bold">
         <ol class="breadcrumb inline-block padding-left-0">
            <li><a>Master</a></li>
            <li><a x-ui-sref="app.master.customer">General</a></li>
            <li><a x-ui-sref="app.master.customer.customergroup">Customer Group</a></li>
            <li><a>View</a></li>
         </ol>
      </div>
      <div class="panel-body" ng-init="init()">
         <form class="form-horizontal" name="CustomerGroupForm" novalidate method="post">
            <div class="row">
               <div class="">
                  <fieldset>
	                     <div class="form-group">
		                     <label class="col-md-5 control-label" style="font-weight : bold;"> Group Name : </label>
		                     <label class="col-md-3 control-label text-left" style="font-weight : bold;">{{CustomerGroupData.customergroupname}}</label>
		                     
	                     </div>
	                     <label class="col-md-6 control-label"> CUSTOMER LIST: <span style="color: red;"></span>
	                     </label>
                  </fieldset>
               </div>
               <div class="col-sm-12">
                  <br>
                  <div class="col-sm-1"></div>
                  <div class="col-sm-12 " id="checkboxDiv">
                    <div class="form-group">
                      <div class="form-group">           
                         <div class="newspaper">
                         <label  id="checkboxLabel" class="col-md-12" ></label>
                         </div> 
                      </div>
                    </div>
                  </div>
               </div>
            </div>
         <br>
         <div class="form-actions">
            <br>
            <br>
            <div class="row">
               <div class="col-md-12"> 
                  <button class="btn btn-danger" type="reset" ng-click="cancel()">
                  <i class="fa fa-close"></i>
                  Back
                  </button>
               </div>
            </div>
         </div>
         </form>
      </div>
   </div>
</div>