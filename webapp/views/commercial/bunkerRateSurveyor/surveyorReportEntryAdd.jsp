<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
   <%@include file="/views/layout/panel-header-form.jsp"%>
  <div class="panel-body">
   <form name="surveyReportEntryForm" class="form-horizontal" novalidate>
    <div class="row book-widget-row">
     <div class="col-sm-12">
	     <div class="col-sm-4">
		    <div class="form-group" ng-if="edit">
	       		<label for="inputPassword" class="col-md-5 control-label">SR Entry No</label>
	       		<div class="col-md-7">
	       			 <input type="text" class="form-control input-sm" ng-model="surveyReportEntryData.surveyorEntryNo" ng-disabled="true" />
	       		</div>
	      	</div>
	      	<div class="form-group">
		        <label class="col-md-5 control-label">Bunker Confirm No</label>
		        <div class="col-md-7">
		        	 <selectivity list="arrangedBunkerConfirmList" property="surveyReportEntryData.bunkerConfNo" id="txtBunkerConf" ng-if="!edit"></selectivity>
		        	 <input type="text" class="form-control" id="txtBunkerConf" name="Bunker Confirm No " ng-model="surveyReportEntryData.bunkerConfNo" ng-if="edit" ng-disabled="true" />
		        </div>
	       	</div>		    
	     	<div class="form-group">
		        <label class="col-md-5 control-label">Surveyor Date<span style="color:red;"> *</span></label>
		        <div class="col-md-7">
		          	<div class="input-group input-append date" id="surveyor_Date">
			          <input type="text" class="form-control input-sm" name="Surveyor Date" id="txtSurveyorDate"
			          ng-model="surveyReportEntryData.surveyorDate" placeholder='dd/mm/yyyy' 
			          validation="required" friendly-name="Surveyor Date" />
			          <span class="input-group-addon add-on">
			           <span class="glyphicon glyphicon-calendar"></span>
			          </span>
			        </div>
		        </div>
	     	</div>
	     	
	     		     	  	
	    </div>
	    <div class="col-sm-4">
			<div class="form-group ">
		        <label class="col-md-5 control-label">Vessel</label>
		        <div class="col-md-7">
			        <!-- <selectivity list="vesselList" property="surveyReportEntryData.vesselCode" id="txtVesselCode"></selectivity> -->
			        <input type="hidden" class="form-control" id="txtVesselCode" name="Vessel " ng-model="surveyReportEntryData.vesselCode" ng-disabled="true" />
			        <input type="text" class="form-control" id="txtVesselName" name="Vessel " ng-model="surveyReportEntryData.vesselName" ng-disabled="true" /> 			        
		        </div>
	       	</div>	      
	       	<div class="form-group">
		        <label class="col-md-5 control-label">Supplier</label>
		        <div class="col-md-7">
		        	 <!-- <selectivity list="supplierList" property="surveyReportEntryData.supplierCode" id="txtSupplierCode"></selectivity> -->
		        	 <input type="hidden" class="form-control" id="txtSupplierCode" name="Supplier " ng-model="surveyReportEntryData.supplierCode" ng-disabled="true" />
		        	 <input type="text" class="form-control" id="txtSupplierName" name="Supplier " ng-model="surveyReportEntryData.supplierName" ng-disabled="true" />
		        </div>
	       	</div>
	    </div>
	  	<div class="col-sm-4">
		  	
	       	<div class="form-group ">
		        <label class="col-md-5 control-label">Port</label>
		        <div class="col-md-7">
			       <!-- <selectivity list="portList" property="surveyReportEntryData.portCode" id="txtPortCode"></selectivity> -->	        
			       <input type="hidden" class="form-control" id="txtPortCode" name="Port" ng-model="surveyReportEntryData.portCode" ng-disabled="true" />
			        <input type="text" class="form-control" id="txtPortName" name="Port" ng-model="surveyReportEntryData.portCode" ng-disabled="true" />
		        </div>
	       	</div>
	       	<div class="form-group">
		        <label class="col-md-5 control-label">Surveyor</label>
		        <div class="col-md-7">
		         	 <!-- <selectivity list="surveyorList" property="surveyReportEntryData.surveyor" id="txtSurveyor"></selectivity> -->
		         	 <input type="hidden" class="form-control" id="txtSurveyor" name="Surveyor" ng-model="surveyReportEntryData.surveyor" ng-disabled="true" />
			        <input type="text" class="form-control" id="txtSurveyorName" name="Port" ng-model="surveyReportEntryData.surveyorName" ng-disabled="true" />
		        </div>
	       	</div>
	  	</div>
    </div>
   </div>
    <div class="table-responsive clear">
      <table class="table table-striped b-t b-light">
        <thead>
          <tr>
            <th colspan=1 class="width_1"></th>
            <th colspan=1 class="width_10 text-center">Fuel Type</th>
            <th colspan=1 class="width_10 text-center">Nominated (MT)</th>
            <th colspan=1 class="width_10 text-center">As per BDN (MT)</th>
            <th colspan=1 class="width_10 text-center">As per Surveyor</th>
            <th colspan=1 class="width_10 text-center">Supply Date</th>
          <!--   <th colspan=1 class="width_8 text-center">LPO</th>
            <th colspan=1 class="width_8 text-center">Survey Cost</th>
            <th colspan=1 class=" width_10 text-center">Surveyor's Invoice</th> -->
            <th colspan=1 class="width_1"></th>
          </tr>
        </thead>
        <tbody ng-repeat="(trIndex, row) in surveyReportEntryData.srtables">        
        	<tr>
	            <td><label class="i-checks m-b-none"> <input type="checkbox" ng-model="row.select" id="section{{trIndex}}"><i></i></label></td>
	            <td class="padding-both-side-2">
	            	<div class="row">
	            		<div class="col-xs-12">
		              		<selectivity list="fueltypeList" property="row.fueltype" id="txtFuelType{{trIndex}}"
		              		 name="Fuel Type"></selectivity>
	        			</div>
	        		</div>
	        	</td>
	        	<!-- Sub Account Code -->
	        	<td class="padding-both-side-2">
	            	<div class="row">
	            		<div class="col-xs-12">
	            		<input type="text" class="form-control input-sm text-right"  
										 id="txtNominated{{trIndex}}" 	ng-model="row.nominated"  name="Nominated{{trIndex}}"  friendly-name="{{ 'Row' + $index + '(Nominated)'}}" validation="required"  	
										ng-pattern-restrict="^\d+(?:\.\d{0,4})?$" />
	            		
	            		<!-- <input type="text" class="form-control input-sm" id="txtNominated{{trIndex}}"
	            			ng-model="row.nominated" validation="required"  name="Nominated{{trIndex}}"
							friendly-name="{{ 'Row' + $index + '(Nominated)'}}" />	 -->	              		
	        			</div>
	        		</div>
	        	</td>
	        	<td class="padding-both-side-2">
	            	<div class="row">
	            		<div class="col-xs-12">
	            		<input type="text" class="form-control input-sm text-right" id="txtAsPerBDN{{trIndex}}"
	            			ng-model="row.asPerBDN" validation="required"  name="As Per BDN"
							friendly-name="{{ 'Row' + $index + '(As Per BDN)'}}" ng-pattern-restrict="^\d+(?:\.\d{0,4})?$"/>		              		
	        			</div>
	        		</div>
	        	</td>	        	
		        <td class="padding-both-side-2">
		        	<div class="row">
	            		<div class="col-xs-12">
		              		<input type="text" class="form-control input-sm text-right" id="txtAsPerSurveyor{{trIndex}}"
	            			ng-model="row.asPerSurveyor" validation="required"  name="AsPerSurveyor"
							friendly-name="{{ 'Row' + $index + '(AsPerSurveyor)'}}" ng-pattern-restrict="^\d+(?:\.\d{0,4})?$"/>		
	        			</div>
	        		</div>
	        	</td>
	          	<td class="width_10">
	          		<div class="row">
	            		<div class="col-xs-12">
								<input type="text" class="form-control input-sm"
									name="todate" id="txtSupplyDate{{trIndex}}"
									ng-model="row.supplyDate" placeholder='dd/mm/yyyy' ng-disabled="true" /> 
									<!-- <span class="input-group-addon add-on"> <span
									class="glyphicon glyphicon-calendar"></span> </span> -->
		            	           			
	              		</div>
	              	</div>
	            </td>
	           <!--  <td>
	            	<div class="row">
	            		<div class="col-xs-12">
	         	  			<input type="text" class="form-control input-sm" id="txtLPO{{trIndex}}" 
	         	  			data-ng-model="row.lpo" validation="required"  name="LPO{{trIndex}}"
							friendly-name="{{ 'Row' + $index + '(LPO)'}}" />
	              		</div>
	              	</div>
	            </td>
	            
	             <td>
		           	<div class="row">
		           		<div class="col-xs-12">
		        	  		<input type="text" class="form-control input-sm" id="txtSurveyCost{{trIndex}}" 
	         	  			data-ng-model="row.surveyCost" validation="required"  name="Survey Cost{{trIndex}}"
							friendly-name="{{ 'Row' + $index + '(Survey Cost)'}}" />
		             	</div>
		            </div>
	            </td>
	            
	            <td>
		           	<div class="row">
		           		<div class="col-xs-12">
		        	  		<input type="text" class="form-control input-sm" id="txtSurveyorInvoice{{trIndex}}" 
	         	  			data-ng-model="row.surveyorInvoice" validation="required"  name="Surveyor Invoice{{trIndex}}"
							friendly-name="{{ 'Row' + $index + '(Survey Cost)'}}" />
		             	</div>
		            </div>
	            </td>	 -->           
	    	</tr>	           
      	</tbody>
      </table>
      <div class="padding-right-5" id="AddOrRmvebtn">
           <button ng-click="addRow(surveyReportEntryData.srtables)" class="btn btn-sm btn-info" tooltip="Add Row" ng-disabled="" type="button">
            <i class="fa fa-plus"></i>
           </button>
           <button ng-click="removeRow(surveyReportEntryData.srtables)" class="btn btn-sm btn-danger" type="button" tooltip="Delete">
            <i class="fa fa-trash-o"></i>
           </button>
      </div> <!-- /padding-right-5 - /AddOrRmvebtn -->
      
	 	<div class="row">
	     <div class="col-sm-12 col-md-12 col-lg-12">
	      <div class="content">
	      	<div class="form-actions">
	        <div class="row">
	         <div class="col-md-12">
	          <button class="btn btn-success" type="button" ng-if="!edit" ng-click="submit(surveyReportEntryForm)" >
	           <i class="fa fa-save"></i>
	           Save
	          </button>
	          <button class="btn btn-success" type="button" ng-if="edit" ng-click="submit(surveyReportEntryForm)" >
	           <i class="fa fa-save"></i>
	           Update
	          </button>
	          <button class="btn btn-danger" ng-click="cancel()" type="button">
	           <i class="fa fa-close"></i>
	           Cancel
	          </button>
	         </div>
	        </div>
	       </div>
	      </div>
	     </div>
	    </div>      
	</div>    <!-- /table-responsive -->	 
   </form>
  </div>
 </div>
</div>