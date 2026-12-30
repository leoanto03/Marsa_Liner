<style>
.row

{
margin-bottom: 19px;
}
</style>

<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
  <div class="panel-heading panel-heading-form font-bold">
  <ol class="breadcrumb in line-block padding-left-10">
    <li>
     <a>Operations</a>
    </li>
    <li>
   <a>Transhipment</a>
    </li>
    <li>
     <a>Transhipment Loading</a>
    </li>
   </ol>
  </div>
  </div>
    <div class="panel-body">
      <form class="form-horizontal" name="transhipmentLoadingForm" role="form" novalidate  > 
     <div class="row">
      <div class="col-sm-12 col-md-12 col-lg-12">
         <div style="overflow: scroll; height: 150px;width: 100% ;overflow-x: hidden;overflow-y: hidden;">
       <div id="transLoadingHandson" class="handsontable"></div>
      </div>
     </div>
     </div>
     <div class="row book-widget-row" >
         <div class="col-md-3 ">
             <label class="col-md-4 col-md-offset-1 control-label">VESSEL</label>
        <div class="col-md-6">
        
        <selectivity list="vesselList" property="transhipmentLoading.vesselId"
          id="vesselId" ng-model="transhipmentLoading.vesselId" name="vesselId"  validation="required" 
          friendly-name="VESSEL" form-name="transhipmentLoadingForm"></selectivity>
        
        
			
        </div>
        </div>
     <div class="col-md-3">
        <div class="form-group form-group-label-left">
        <label class="col-md-4 col-md-offset-2 control-label">VOYAGE</label>
        <div class="col-md-6">
        
         <selectivity list="voyageList" property="transhipmentLoading.voyageId"
          id="voyageId" ng-model="transhipmentLoading.voyageId" name="voyageId"  validation="required" 
          friendly-name="VOYAGE" form-name="transhipmentLoadingForm"></selectivity>
        
        
        </div>
       </div>
      </div> 
          <div class="col-md-3">
        <div class="form-group form-group-label-left">
        <label class="col-md-4 col-md-offset-2 control-label">POL SEQ</label>
        <div class="col-md-6">
        <selectivity list="polSeqList" property="transhipmentLoading.polSequence"
          id="polSequence" ng-model="transhipmentLoading.polSequence" name="polSequence"  validation="required" 
          friendly-name="POL SEQ" form-name="transhipmentLoadingForm"></selectivity>
        
        
        </div>
       </div>
      </div> 
          <div class="col-md-3">
        <div class="form-group form-group-label-left">
        <label class="col-md-4 col-md-offset-2 control-label">POD SEQ</label>
        <div class="col-md-6">
          <selectivity list="podSeqList" property="transhipmentLoading.podSequence"
          id="podSequence" ng-model="transhipmentLoading.podSequence" name="podSequence"  validation="required" 
          friendly-name="POD SEQ" form-name="transhipmentLoadingForm"></selectivity>
        
        
        </div>
       </div>
      </div> 
     <div>
</div>
  </div>
  
    <div class="form-actions">
        <div class="row">
         <div class="col-md-12">
          <button class="btn btn-success" type="button" ng-click="saveData(transhipmentLoadingForm)">
           <i class="fa fa-save"></i>
           Assign
          </button>
           <button class="btn btn-danger" type="button" ng-click="cancel()">
            <i class="fa fa-close"></i>
           Cancel
          </button>    
          
          <button class="btn btn-info" type="button" ng-click="reassign()">
            
           Re Assign
          </button>          
      
         </div>
        </div>
       </div>
       </form>
  </div>
  </div>
<script type="text/ng-template" id="confirmationinfo">

<div class="modal-header"> Confirm </div>
<div class="row">
 <div class="col-lg-12">
  <div class="col-lg-12">  
  {{msg}}
  </div>
 </div> 
</div>
<div class="modal-footer">

 <button class="btn btn-info" type="button" ng-click="okconfirm()">OK</button>
 <button class="btn btn-danger" type="button" ng-click="closeDialog()">Cancel</button>
</div>
 </script>
