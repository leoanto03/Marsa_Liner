<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>

<script>
$(document).ready(function()
        {   
            $(".mnthYear").datepicker({
                dateFormat: 'MM yy',
                changeMonth: true,
                changeYear: true,
                showButtonPanel: true,

                onClose: function(dateText, inst) {
                    var month = $("#ui-datepicker-div .ui-datepicker-month :selected").val();
                    var year = $("#ui-datepicker-div .ui-datepicker-year :selected").val();
                    $(this).val($.datepicker.formatDate('MM yy', new Date(year, month, 1)));
                }
            });

            $(".mnthYear").focus(function () {
                $(".ui-datepicker-calendar").hide();
                $("#ui-datepicker-div").position({
                    my: "center top",
                    at: "center bottom",
                    of: $(this)
                });
            });
        });
 
   
</script>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
 		<div class="panel-body">
			<form class="form-horizontal" name="dgform" >
				<div class="row">
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
						
								 <div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">DANGEROUS REQUEST NO :</label> 
								<div class="col-md-5">
 									<input type="text" class=" form-control input-sm" name="dgReqNo" form-name="dgform"
										ng-model="dg.dgReqNo" disabled="disabled">
								</div>
							</div> 
							
							<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">Status :</label> 
								<div class="col-md-5">
 									<input type="text" class=" form-control input-sm" name="dg.statusView" form-name="dgform"
										ng-model="dg.statusView" disabled="disabled">
								</div>
							</div> 
							
							<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">Requested By</label> 
								<div class="col-md-5">
								
                               <label class="col-md-6 control-label">{{dg.requestedBy}}</label>
								 
								</div>
							</div>
							
							<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">Requested Date </label> 
								<div class="col-md-5">
								
                               <label class="col-md-6 control-label">{{dg.requestedDt}}</label>
								 
								</div>
							</div>
							
							
							
							<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">Container Sequence</label> 
								<div class="col-md-5">
								
                               <label class="col-md-6 control-label">{{dg.containerSeq}}</label>
								 
								</div>
							</div>
							
				<div class="form-group">
								<label class="col-md-6 control-label">Vessel</label>
								<div class="col-md-5">
									<selectivity list="vesselist" property="dg.vessel" name="vessel" disabled = true
										 ng-model="dg.vessel"  ></selectivity>


								</div>
							</div>
							
							<div class="form-group">
								<label class="col-md-6 control-label">Voyage</label>
								<div class="col-md-5">
									<selectivity list="voyageList" disabled = true
										property="dg.voyage" name="voyage" ng-model="dg.voyage"  
										 ></selectivity>
								</div>

							</div>
				
							
							
					
							<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">No/Size/Type of Container</label> 
								<div class="col-md-5">
							 
							 <label class="control-label col-md-6 col-lg-6">{{dg.containerType}}</label> 
								 
								</div>
							</div>
						 
							<div class="form-group">
								<label class="col-md-6 control-label">POL</label>
								<div class="col-md-5">
								 
									<selectivity list="voyagePolList"disabled =  true
										property="dg.pol" name="pol"></selectivity>
								</div>
							</div>
							
					<div class="form-group">
								<label class="col-md-6 control-label">POD</label>
								<div class="col-md-5">
									<selectivity list="voyagePodList" disabled =  true
										property="dg.pod" name="pod"></selectivity>
								</div>
							</div>
						<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">Destination</label> 
								<div class="col-md-5">
								
					              <label class="control-label col-md-6 col-lg-6">{{dg.destination}}</label> 
 									 
								</div>
							</div>
							 
							<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">Booking Number</label> 
								<div class="col-md-5">
								
								<label class="control-label col-md-6 col-lg-6">{{dg.bookingNo}}</label> 
								 
								</div>
							</div>
							<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">Gross Weight</label> 
								<div class="col-md-5">
 																<label class="control-label col-md-6 col-lg-6">{{dg.grossWeight}}</label> 
 								</div>
							</div>
			
			
			                    <div class="form-group" ng-if = "dg.statusView == 'Rejected'" >
								<label class="control-label col-md-6 col-lg-6">Reject Remarks</label> 
								<div class="col-md-5">
 							    <label class="control-label col-md-6 col-lg-6">{{dg.reject_remarks}}</label> 
 								</div>
							</div>
							
							
							<div class="form-group"  ng-if = "dg.statusView == 'Rejected'" >
								<label class="control-label col-md-6 col-lg-6">Rejected By</label> 
								<div class="col-md-5">
									 
							 <label class="control-label col-md-6 col-lg-6">{{dg.rejectedBy}}</label> 
										
										
								</div>
							</div>
							
							
							
							<div class="form-group"  ng-if = "dg.statusView == 'Rejected'" >
								<label class="control-label col-md-6 col-lg-6">Reject Date </label> 
								<div class="col-md-5">
									 
							 <label class="control-label col-md-6 col-lg-6">{{dg.rejectedDt}}</label> 
										
										
								</div>
							</div>
							
							
							
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							  
						         <div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">Number and Type of Outer Packing</label> 
								<div class="col-md-5">
								
																<label class="control-label col-md-6 col-lg-6">{{dg.outerPacking}}</label> 
								 
										
										
								</div>
							</div>
							<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">Number and Type of Inner Packing</label> 
								<div class="col-md-5">
								
							 <label class="control-label col-md-6 col-lg-6">{{dg.innerPacking}}</label> 
								 
								</div>
							</div>
							<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">Is Outer Packing U.N Test Marked</label> 
								<div class="col-md-5">
																
								 <label class="control-label col-md-6 col-lg-6">{{dg.testMarked}}</label> 
								
								 
								</div>
							</div>	 
											<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">UN Number</label> 
								<div class="col-md-5">
								
							 <label class="control-label col-md-6 col-lg-6">{{dg.unNo}}</label> 
								
 								</div>
							</div>	
							
									<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">Proper Shipping Name</label> 
								<div class="col-md-5">
									 
									 
								 <label class="control-label col-md-6 col-lg-6">{{dg.shippingName}}</label> 
										
								</div>
							</div>	
							
							<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">Technical Name</label> 
								<div class="col-md-5">
								
																<label class="control-label col-md-6 col-lg-6">{{dg.technicalName}}</label> 
								 
								</div>
							</div>	
							
									<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">IMO Class</label> 
								<div class="col-md-5">
								
																<label class="control-label col-md-6 col-lg-6">{{dg.dgClass}}</label> 
								 
								</div>
							</div>	
							
									<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">Packing Group</label> 
								<div class="col-md-5">
								<select class="form-control input-sm" name="packingGroup" disabled = true  form-name="dgform"
								   ng-model="dg.packingGroup" >
 						             <option value="1">I</option>
						             <option value="2">II</option>
						             <option value="3">III</option> 
						             <option value="4">IV</option> 
						              <option value="5">V</option>
 		   						</select> 
								</div>
							</div>
								
							<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">Net Weight</label> 
								<div class="col-md-5">
								
								 <label class="control-label col-md-6 col-lg-6">{{dg.netWeight}}</label> 
								 
								</div>
							</div>
							
							<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">Remarks</label> 
								<div class="col-md-5">
								
								 <label class="control-label col-md-6 col-lg-6">{{dg.remarks}}</label> 
								 
								 
								</div>
							</div>
								
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
						
								<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">Flash Point : </label> 
								<div class="col-md-5">
									 
								 <label class="control-label col-md-6 col-lg-6">{{dg.flashPoint}}</label> 
										
										
								</div>
							</div>
								<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">Any Subsidiary Risk Label</label> 
								<div class="col-md-5">
								 
								 <label class="control-label col-md-6 col-lg-6">{{dg.subsidaryLevel}}</label> 
										
								</div>
							</div>
										<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">EMS and MFAG number : </label> 
								<div class="col-md-5">
								 
										<label class="control-label col-md-6 col-lg-6">{{dg.emsMfagNo}}</label>
								</div>
							</div>
						
							
						<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">Marine Pollutant</label> 
								<div class="col-md-5">
								<select class="form-control input-sm" name="marinePollutant"   disabled = true form-name="dgform"
								   ng-model="dg.marinePollutant" >
 						             <option value="Y">Yes</option>
						             <option value="N">No</option> 
 		   						</select> 
								</div>
							</div>
							<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">State</label> 
								<div class="col-md-5">
								<select class="form-control input-sm" name="solidLiquid" disabled = true  form-name="dgform"
								   ng-model="dg.solidLiquid" >
 						             <option value="solid">Solid</option>
						             <option value="liquid">Liquid</option> 
						             <option value="gas">Gas</option> 
 		   						</select> 
								</div>
							</div>
							
							<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">Capacity of Drums in Litres(If Applicable) : </label> 
								<div class="col-md-5">
									 
					 <label class="control-label col-md-6 col-lg-6">{{dg.drumCapacity}}</label> 
										
								</div>
							</div>
							
							<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">Emergency Contact : </label> 
								<div class="col-md-5">
 									 <label class="control-label col-md-6 col-lg-6">{{dg.emergencyContact}}</label> 
										
								</div>
							</div>
							
							<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">Limited Quantity</label> 
								<div class="col-md-5">
								<select class="form-control input-sm" name="EmergencyContact"  disabled = true  form-name="dgform"
								   ng-model="dg.limitedQty" >
 						             <option value="Y">Yes</option>
						             <option value="N">No</option> 
 		   						</select>
									 
								</div>
							</div>
							
							<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">Excepted Quantity</label> 
								<div class="col-md-5">
 								<select class="form-control input-sm" name="EmergencyContact" disabled = true  form-name="dgform"
								   ng-model="dg.exceptedQty" >
 						             <option value="Y">Yes</option>
						             <option value="N">No</option> 
 		   						</select> 
 		   						
 								</div>
							</div>
							 
							
							<security:authorize access="hasRole('${form_code}_${upload}')">
					<div class="form-group" >							
							<label class="control-label col-md-3 col-lg-3">Attachment files:</label>
							<br>
 								<div class="col-sm-12 col-md-8 col-lg-8">
						<div class="" ng-repeat="(tIndex, filelist) in dg.files">
								<a id="tbnewExport{{tIndex}}" style="display: none"
											href="{{filelist.filepath}}"
											download="{{filelist.filename}}"></a> 
											{{tIndex+1}} ) <a ng-click="downloadNewFile(tIndex)" style="color:green">{{filelist.filename}}</a>
											  <div ng-if="filelist.bunkerCode==''">
											{{tIndex+1}} ) <a style="color:green">{{filelist.filename}}</a>
											<button class="btn btn-default input-sm" type="button"
											ng-click="deleteuploadfiles(filelist.filename)" data-toggle="tooltip" title="Delete file">
											<i class="fa fa-trash"></i>
										</button>
											</div>
							
							</div>
					</div>
							</div>
							 
        
       </security:authorize> 
								
						</fieldset>
					</div>
				</div>
				<div class="form-actions">
					<div class="row">
						<div class="col-md-12">
  							<button class="btn btn-danger" type="reset"
								class="btn btn-success" ng-click="cancel()">
								<i class="fa fa-close"></i> Cancel
							</button>
						</div>
					</div>
				</div>
			</form>
		</div>
	</div>
</div>