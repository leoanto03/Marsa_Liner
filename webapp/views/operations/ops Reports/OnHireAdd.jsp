<style>
.equi-align{margin:0 !important;line-height:30px !important;}
.text-right{text-align:right !important;}
.textareath{resize:vertical;max-height:124px;}
</style>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
   <%@include file="/views/layout/panel-header-form.jsp"%>
      <div class="panel-body">
    <form class="form-horizontal"  name="OnHireForm"  >
    <div class="row">
     <div class="col-sm-12 col-md-12 col-lg-6">
      <fieldset>
        <div class="form-group">
        <label class="col-md-4 control-label">Vessel Name
         <span style="color: red;">*</span>
         </label>
        <div class="col-md-5">
        <selectivity list="vesselList" property="OnHireDate.vesselCode" id="vesselName" ></selectivity>
       </div>
       </div>
        <div class="form-group">
	        <label class="col-md-4 control-label">
	         Service
	        </label>
	        <div class="col-md-5">
	        <label  class="form-control input-sm">{{OnHireDate.service}}</label>
	        </div>
	       </div>
	       
	        <div class="form-group" ng-if="userCode=='E403' || userCode=='E868' || userCode=='E046' || userCode=='E367' || userCode=='M001'">
	        <label class="col-md-4 control-label">
	         Port other than Plan Voyage
	        </label>
	        <div class="col-md-5">
	        
	        <input type="checkbox"
											class="checkbox style-0" checked="checked"
											ng-click="openPort(OnHireDate.otherPort)"
											name="otherPort"
											ng-model="OnHireDate.otherPort"
											data-ng-click="openPort(OnHireDate.otherPort)"> <i></i>
	        </div>
	        
	       </div>
	       
	       
          <div class="form-group">
        <label class="col-md-4 control-label">On Hire
        <span style="color: red;">*</span>
          </label>
        <div class="col-md-5">
          <!-- <bootstrapdatetimepicker  property="OnHireDate.onHireFrom" id="onHireFrom"></bootstrapdatetimepicker>  -->
          <ng-bs3-datepicker date-format="DD/MM/YYYY HH:mm" ng-model="OnHireDate.onHireFrom" property="OnHireDate.onHireFrom" id="onHireFrom" />
        </div>
       </div>
    
    <!-- REPLACE WITH THIS: -->
<div class="form-group">
    <label class="col-md-4 control-label">Redelivery
        <!-- REMOVED the red * span -->
    </label>
    <div class="col-md-5">
        <ng-bs3-datepicker date-format="DD/MM/YYYY HH:mm" 
            ng-model="OnHireDate.onHireTo" 
            property="OnHireDate.onHireTo" 
            id="onHireTo"
            ng-required="false" />
        <!-- Add a clear button -->
        <a href="" ng-click="OnHireDate.onHireTo=null" 
           ng-show="OnHireDate.onHireTo" 
           style="font-size:11px;color:red;">
           &times; Clear Date
        </a>
    </div>
</div>
    
                    
        <div class="form-group">
        <label class="col-md-4 control-label">
         Bunker Qty
         </label>
        <div class="col-md-8">
        <div class="col-md-4 nopadding">
        <label class="col-md-5 nopadding equi-align">FO(HS) Qty</label>
        <div class="col-md-7 nopadding">
        <input type="text" class="form-control input-sm text-right" name="bunkerOffHireFromFo"  
        ng-model="OnHireDate.bunkerOnHireFromQty"  placeholder=0.0
        id="bunkerOffHireFromFo"  >
        </div>
        </div>
         <div class="col-md-4 nopadding">
         <label class="col-md-5 nopadding equi-align">GO Qty</label>
        <div class="col-md-7 nopadding">
         <input type="text" class="form-control input-sm text-right" name="bunkerOffHireFromDo"  
         ng-model="OnHireDate.bunkerOnHireDoQty"  placeholder=0.0
         id="bunkerOffHireFromDo"  >
         </div>
         </div>
        </div>
       </div>
             
        <div class="form-group">
        <label class="col-md-4 control-label">
         Redelivery Bunker Qty
         </label>
        <div class="col-md-8">
       <div class="col-md-4 nopadding">
        <label class="col-md-5 nopadding equi-align">FO(HS) Qty</label>
        <div class="col-md-7 nopadding">
        <input type="text" class="form-control input-sm text-right" name="bunkerRecordFromFo"  
        ng-model="OnHireDate.redeilveryFoQty"  placeholder=0.0
        id="bunkerRecordFromFo"  >
        </div>
        </div>
         <div class="col-md-4 nopadding">
         <label class="col-md-5 nopadding equi-align">GO Qty</label>
        <div class="col-md-7 nopadding">
         <input type="text" class="form-control input-sm text-right" name="totalOffHire"  
         ng-model="OnHireDate.redeilveryDoQty"  placeholder=0.0
         id="bunkerRecordFromDo"  >
         </div>
         </div>
        </div>
       </div>
       
        <div class="form-group">
        <label class="col-md-4 control-label">
         Bunker Qty
         </label>
        <div class="col-md-8">
      <!--  <div class="col-md-4 nopadding">
        <label class="col-md-5 nopadding equi-align">LS FO Qty</label>
        <div class="col-md-7 nopadding">
        <input type="text" class="form-control input-sm text-right" name="lsfoQty"  
        ng-model="OnHireDate.lsfoQty"  placeholder=0.0
        id="lsfoQty"  >
        </div>
        </div> -->
        
         <div class="col-md-4 nopadding">
        <label class="col-md-5 nopadding equi-align">LSMGO Qty</label>
        <div class="col-md-7 nopadding">
        <input type="text" class="form-control input-sm text-right" name="lsmgoQty"  
        ng-model="OnHireDate.lsmgoQty"  placeholder=0.0
        id="lsmgoQty"  >
        </div>
        </div>
        </div>
       </div>
       
 
       
        <div class="form-group">
        <label class="col-md-4 control-label">
         Bunker Qty
         </label>
        <div class="col-md-8">
       <!-- <div class="col-md-4 nopadding">
        <label class="col-md-5 nopadding equi-align">HSFO Qty</label>
        <div class="col-md-7 nopadding">
        <input type="text" class="form-control input-sm text-right" name="hsfoQty"  
        ng-model="OnHireDate.hsfoQty"  placeholder=0.0
        id="hsfoQty"  >
        </div>
        </div >-->
        
          <div class="col-md-4 nopadding">
        <label class="col-md-5 nopadding equi-align">VLSFO Qty</label>
        <div class="col-md-7 nopadding">
        <input type="text" class="form-control input-sm text-right" name="vlsfoQty"  
        ng-model="OnHireDate.vlsfoQty"  placeholder=0.0
        id="vlsfoQty"  >
        </div>
        </div>
        </div>
       </div>
              </fieldset>
     </div>
     <div class="col-sm-12 col-md-12 col-lg-6">
      <fieldset>
      <div class="form-group">
        <label class="col-md-4 control-label">
         Voyage
         <span style="color: red;">*</span>
        </label>
        <div class="col-md-5">
         <selectivity list="voyageList" property="OnHireDate.voyageId" id="voyageName" 
         object="selectedVoyage"></selectivity>
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-4 control-label">Place On Hire
        </label>
        <div class="col-md-5">
       <!--  <input type="text" class="form-control input-sm" ng-model="OnHireDate.portId" name="portOfCall"
        typeahead="port.speed as port.text for port in portOffList | filter:$viewValue" 
        typeahead-editable="false" ng-blur="clearUnselected()"
        typeahead-on-select='setSelected($item)'/> -->
               <!-- <selectivity list="portOffList" property="OffHireDate.portId" id="portId"></selectivity> -->
               <selectivity list="portOffList" property="OnHireDate.portId" id="portId" ></selectivity> 
        
        </div>
       </div>


      
       <div class="form-group">
        <label class="col-md-4 control-label">
         Reasons On Hire
        </label>
        <div class="col-md-5">
        <textarea ng-model="OnHireDate.reasonOnHire" id="reasonOnHire"  name="reasonOnHire" 
        class="custom-scroll width_100 textareath"
         rows="5"  ></textarea>
        </div>
       </div>
       
            <div class="form-group">
        <label class="col-md-4 control-label">
         Bunker Rate
         </label>
        <div class="col-md-8">
        <div class="col-md-4 nopadding">
        <label class="col-md-5 nopadding equi-align">FO(HS) Rate</label>
        <div class="col-md-7 nopadding">
        <input type="text" class="form-control input-sm text-right" name="bunkerOnHireFromRate1"  
        ng-model="OnHireDate.bunkerHireFromFo" placeholder=0.0
         id="bunkerOnHireFromRate"  >
        </div>
        </div>
         <div class="col-md-4 nopadding">
         <label class="col-md-5 nopadding equi-align">GO Rate</label>
        <div class="col-md-7 nopadding">
         <input type="text" class="form-control input-sm text-right" name="bunkerOnHireFromDo"  
         ng-model="OnHireDate.bunkerHireFromDo" placeholder=0.0
          id="bunkerOnHireFromRate"  >
         </div>
         </div>
        </div>
       </div>
             
        <div class="form-group">
        <label class="col-md-4 control-label">
        Redelivery Bunker Rate
         </label>
        <div class="col-md-8">
        <div class="col-md-4 nopadding">
        <label class="col-md-5 nopadding equi-align">FO(HS) Rate</label>
        <div class="col-md-7 nopadding">
        <input type="text" class="form-control input-sm text-right" name="totalBunkerFo"  placeholder=0.0
        ng-model="OnHireDate.bunkerOnHireFromFo"  id="bunkerForate"  >
        </div>
        </div>
         <div class="col-md-4 nopadding">
         <label class="col-md-5 nopadding equi-align">GO Rate</label>
        <div class="col-md-7 nopadding">
         <input type="text" class="form-control input-sm text-right" name="totalBunkerDo"  placeholder=0.0
         ng-model="OnHireDate.bunkerOnHireFromDo"  id="bunkerDorate"  >
         </div>
         </div>
        </div>
       </div>
       
       <div class="form-group">
        <label class="col-md-4 control-label">
        Bunker Rate
         </label>
        <div class="col-md-8">
         <!--  <div class="col-md-4 nopadding">
         <label class="col-md-5 nopadding equi-align">LS FO Rate</label>
        <div class="col-md-7 nopadding">
         <input type="text" class="form-control input-sm text-right" name="lsfoRate"  
         ng-model="OnHireDate.lsfoRate"  placeholder=0.0
         id="lsfoRate"  >
         </div>
         </div> -->
          <div class="col-md-4 nopadding">
         <label class="col-md-5 nopadding equi-align">LSMGO Rate</label>
        <div class="col-md-7 nopadding">
         <input type="text" class="form-control input-sm text-right" name="lsmgoRate"  
         ng-model="OnHireDate.lsmgoRate"  placeholder=0.0
         id="lsmgoRate"  >
         </div>
         </div>
        </div>
       </div>
          <div class="form-group">
        <label class="col-md-4 control-label">
        Bunker Rate
         </label>
        <div class="col-md-8">
           <!-- <div class="col-md-4 nopadding">
         <label class="col-md-5 nopadding equi-align">HSFO Rate</label>
        <div class="col-md-7 nopadding">
         <input type="text" class="form-control input-sm text-right" name="hsfoRate"  
         ng-model="OnHireDate.hsfoRate"  placeholder=0.0
         id="hsfoRate"  >
         </div>
         </div> -->
           <div class="col-md-4 nopadding">
         <label class="col-md-5 nopadding equi-align">VLSFO Rate</label>
        <div class="col-md-7 nopadding">
         <input type="text" class="form-control input-sm text-right" name="vlsfoRate"  
         ng-model="OnHireDate.vlsfoRate"  placeholder=0.0
         id="vlsfoRate"  >
         </div>
         </div>
        </div>
       </div>
     
       
         </fieldset>
     </div>
    </div>

    <div class="form-actions">
     <div class="row">
	      <div class="col-md-12">
	      <button class="btn btn-success"  ng-click="submit(OnHireForm);" ng-if="!OnHireDate.edit">
	        <i class="fa fa-save"></i>
	        Save 
	       </button>
          <button class="btn btn-success"  ng-click="submit(OnHireForm);" ng-if="OnHireDate.edit">
         <i class="fa fa-save"></i>
         Update 
        </button>
        
	       <button class="btn btn-danger" type="reset" ng-click="cancel()">
	        <i class="fa fa-close"></i>
	        Cancel
	       </button>
  			</div>
   	</div>
   	</div>
  	</form>
  	</div>

</div>
</div>
