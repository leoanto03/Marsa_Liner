<div class="wrapper-md">
 	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold">
  			 <ol class="breadcrumb inline-block padding-left-0">
			    <li><a>Sales</a></li>
			    <li><a x-ui-sref="app.salesmarketing.pricing">Pricing</a></li>
			    <li><a x-ui-sref="app.salesmarketing.pricing.averagerate">Average Rate Master</a></li>
			    <li><a>Add</a></li>
             </ol>
        </div>
    </div>
</div>
<!--***************************************************** Handsontable ********************************************* -->
<div class="well book-widget-well">
     <div class="row">
        <div class="col-sm-12 col-md-12 col-lg-12">
            <div style="overflow: inherit; height: 300px; width: 100%">
               <div id="exampleGrid" class="handsontable"></div>
            </div>
       </div>
     </div>
     <div class="row">
        <div class="col-sm-6 col-md-6 col-lg-6">
            <button class="btn btn-primary btn-sm" type="button" id="addRow" style="margin-top: 9px;">
        		<i class="fa fa-plus"></i>
       			 Add row
       		</button>
       		<button class="btn btn-danger btn-sm" type="button" id="deleteRow" style="margin-top: 9px;">
        		<i class="fa fa-trash-o"></i>
        		Delete Row
       		</button>
      	</div>
     </div>
</div> 

<div class="form-actions">
     <div class="row">
      	<div class="col-md-12">      
	        <button  class="btn btn-success" ng-if="!AverageRateMasterData.edit" type="submit" ng-click="save()">
	          <i class="fa fa-save"></i>
	           Save
	        </button>
	        <button class="btn btn-success" ng-if="AverageRateMasterData.edit"  type="submit" ng-click="update()"> 
	          <i class="fa fa-save"></i>
	          Update
	       </button>    
	        <button class="btn btn-danger" type="reset"  ng-click="cancel()">
	          <i class="fa fa-close"></i>
	          Cancel
	       </button> 
      	</div>
     </div>
</div>


