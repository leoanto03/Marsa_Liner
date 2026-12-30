<style>
.row
{
margin-bottom: 19px;
}

.ht_clone_left .wtHolder {
  overflow-x: hidden;
  overflow-y: hidden;
}

.ht_clone_top .wtHolder {
  overflow-x: hidden !important;
  overflow-y: hidden !important;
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
      
        <div class="row book-widget-row" >
           <div class="col-md-3 ">
             <label class="col-md-5 col-md-offset-1 control-label"><b>FROM PORT:</b></label>
        <div class="col-md-5">
        
           <label class="col-md-4 col-md-offset-1 control-label text-left">{{transhipmentLoading.pot}}</label>
   
        </div>
        </div>
           <div class="col-md-3 ">
             <label class="col-md-4 col-md-offset-1 control-label"><b>TO PORT:</b></label>
        <div class="col-md-6">
        
           <label class="col-md-4 col-md-offset-1 control-label text-left">{{transhipmentLoading.fpod}}</label>
   
        </div>
        </div>
          <div class="col-md-3 ">
             <label class="col-md-4 col-md-offset-1 control-label"><b>FPOD:</b></label>
        <div class="col-md-6">
        
           <label class="col-md-4 col-md-offset-1 control-label text-left">{{transhipmentLoading.finalpod}}</label>
   
        </div> </div>
           <div class="col-md-3 ">
             <label class="col-md-4 col-md-offset-1 control-label"><b>SLOT</b></label>
        <div class="col-md-6">
        
           <label class="col-md-4 col-md-offset-1 control-label text-left">MARSALINER</label>
   
        </div>
        </div>
       
        </div>

     <div class="row">
      <div class="col-sm-12 col-md-12 col-lg-12">
         <div style="overflow: scroll; height: 300px;width: 100% ;overflow-x: hidden;overflow-y: hidden;">
       <div id="transLoadingHandson" class="handsontable"></div>
      </div>
     </div>
     </div>
     <div class="row book-widget-row" >
        <div class="col-md-5" style="font-size: 14px; padding: 0; color: red;">
          <span style="width: 15px; height: 15px; float: left; background: #ffffff !important;"></span><span>
           *  Vessel will be listed on selecting both FROM PORT and TO PORT.</span><br> <span style="width: 15px; height: 15px; float: left; background: gray"></span><span>
           * Current port rotation.</span>
              <span></span><br><span>
           * For Short Transhipments it is user's responsibility that the containers are updated in system.</span>
        
         </div>
      
     </div>
    
     
     
     <div class="row book-widget-row" >
         <div class="col-md-3 ">
             <label class="col-md-4 col-md-offset-1 control-label"> VESSEL</label>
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
         
       <div class="form-group form-group-label-left">
        <label class="col-md-4 col-md-offset-2 control-label">ROTATION NO</label>
        <div class="col-md-6">
         <label class="col-md-12">{{transhipmentLoading.rotationno}}</label>
        </div>
       </div>
      
       <div class="form-group form-group-label-left">
        <label class="col-md-4 col-md-offset-2 control-label">ETA</label>
        <div class="col-md-6">
         <label class="col-md-12">{{transhipmentLoading.eta}}</label>
        </div>
       </div>
       
       <div class="form-group form-group-label-left">
        <label class="col-md-4 col-md-offset-2 control-label">ETD</label>
        <div class="col-md-6">
         <label class="col-md-12">{{transhipmentLoading.etd}}</label>
        </div>
       </div>
       </div>
       
       
               <!-- <div class="form-group form-group-label-right">
                       <div class="col-md-6">
        <label class="col-md-4 col-md-offset-2 control-label" style="
    width: 117px;">ETA</label>  
       
        <label class="col-md-4 control-label" style="
    MARGIN-LEFT: -54PX;">{{transhipmentLoading.eta}}</label>

       </div>
                 <div class="form-group form-group-label-left">
                       <div class="col-md-6">
        <label class="col-md-4 col-md-offset-2 control-label" style="
    width: 117px;">ETD</label>  
        </div>
        <label class="col-md-4 col-md-offset-2 control-label" style="
    MARGIN-LEFT: -54PX;">{{transhipmentLoading.etd}}</label>

       </div>
      </div>  -->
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
          
          <button class="btn btn-success" type="button" id="assignvoyage"  ng-click = getminvessel(transhipmentLoadingForm);
           ng-if="transhipmentLoading.pot!='' &&  transhipmentLoading.fpod!=''" >
           <i class="fa fa-save"></i>
           Assign
          </button> 
           <button class="btn btn-danger" type="button" ng-click="cancel()">
            <i class="fa fa-close"></i>
           Cancel
          </button>
         
         </div>
        </div>
       </div>
       </form>
  </div>
  </div>
  
  	<table class="table table-bordered">
		<tr>
			<th>M20</th>
			<th>M40</th>
			<th>M45</th>
			<th>D20</th>
			<th>D40</th>
			<th>D45</th>
			<th>R20</th>
			<th>R40</th>
			<th>OOG20</th>
			<th>OOG40</th>
			<th>RI20</th>
			<th>RI40</th>
			<th>MH40</th>
			<th>DH40</th>
			<th>R40</th>
			<th>DI20</th>
			<th>DI40</th>
			<th>MI20</th>
			<th>MI40</th>
			<th>FL20</th>
			<th>FL40</th>
			<th>51_20</th>
			<th>51_40</th>
			<th>Weight</th>
			
		</tr>
		<tr>
			<td> <span class="tool-tip-span">{{calculationdata|sumByKey:'m20'}}</span></td>
			<td><span class="tool-tip-span">{{calculationdata|sumByKey:'m40'}}</span></td>
			<td><span class="tool-tip-span">{{calculationdata|sumByKey:'m45'}}</span></td>
			<td><span class="tool-tip-span">{{calculationdata|sumByKey:'d20'}}</span></td>
			<td><span class="tool-tip-span">{{calculationdata|sumByKey:'d40'}}</span></td>
			<td><span class="tool-tip-span">{{calculationdata|sumByKey:'d45'}}</span></td>
			<td><span class="tool-tip-span">{{calculationdata|sumByKey:'r20'}}</span></td>
			<td><span class="tool-tip-span">{{calculationdata|sumByKey:'r40'}}</span></td>
			<td><span class="tool-tip-span">{{calculationdata|sumByKey:'oog20'}}</span></td>
			<td><span class="tool-tip-span">{{calculationdata|sumByKey:'oog40'}}</span></td>
			<td><span class="tool-tip-span">{{calculationdata|sumByKey:'ri20'}}</span></td>
			<td><span class="tool-tip-span">{{calculationdata|sumByKey:'ri40'}}</span></td>
			<td><span class="tool-tip-span">{{calculationdata|sumByKey:'mh40'}}</span></td>
			<td><span class="tool-tip-span">{{calculationdata|sumByKey:'dh40'}}</span></td>
			<td><span class="tool-tip-span">{{calculationdata|sumByKey:'rh40'}}</span></td>
			<td><span class="tool-tip-span">{{calculationdata|sumByKey:'di20'}}</span></td>
			<td><span class="tool-tip-span">{{calculationdata|sumByKey:'di40'}}</span></td>
			<td><span class="tool-tip-span">{{calculationdata|sumByKey:'mi20'}}</span></td>
			<td><span class="tool-tip-span">{{calculationdata|sumByKey:'mi40'}}</span></td>
			<td><span class="tool-tip-span">0</span></td>
			<td><span class="tool-tip-span">0</span></td>
			<td><span class="tool-tip-span">{{calculationdata|sumByKey:'imc5120'}}</span></td>
			<td><span class="tool-tip-span">{{calculationdata|sumByKey:'imc5120'}}</span></td>
			<td><span class="tool-tip-span">{{calculationdata|sumByKey:'weight'}}</span></td>
		</tr>
	</table>

