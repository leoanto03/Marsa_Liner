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
		   <marquee style="color: #FF4500;font-weight: 400;" onmouseover="this.stop();" onmouseout="this.start();"  scrolldelay="100" 
  ><span style="color :red">After request you will not able to edit your data  and  a mail sent for this request.</span></marquee>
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
								<label class="control-label col-md-6 col-lg-6">Container Sequence</label> 
								<div class="col-md-5">
									<input type="text" class="number-only form-control input-sm" name="dgReqNo" form-name="dgform"
										ng-model="dg.containerSeq" >
								</div>
							</div>
							
				<div class="form-group">
								<label class="col-md-6 control-label">Vessel</label>
								<div class="col-md-5">
									<selectivity list="vesselist" property="dg.vessel" name="vessel"
										 ng-model="dg.vessel"  ></selectivity>


								</div>
							</div>
							
							<div class="form-group">
								<label class="col-md-6 control-label">Voyage</label>
								<div class="col-md-5">
									<selectivity list="voyageList"
										property="dg.voyage" name="voyage" ng-model="dg.voyage"  
										 ></selectivity>
								</div>

							</div>
				
							
							
					
							<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">No/Size/Type of Container</label> 
								<div class="col-md-5">
									<input type="text" class="number-only form-control input-sm" name="containerType" form-name="dgform"
										 ng-model="dg.containerType" >
								</div>
							</div>
						 
							<div class="form-group">
								<label class="col-md-6 control-label">POL</label>
								<div class="col-md-5">
								 
									<selectivity list="voyagePolList"
										property="dg.pol" name="pol"></selectivity>
								</div>
							</div>
							
					<div class="form-group">
								<label class="col-md-6 control-label">POD</label>
								<div class="col-md-5">
									<selectivity list="voyagePodList"
										property="dg.pod" name="pod"></selectivity>
								</div>
							</div>
						<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">Destination</label> 
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" name="destination" form-name="dgform"
										ng-model="dg.destination">
								</div>
							</div>
							 
							<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">Booking Number</label> 
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" name="bookingNo" 
										ng-model="dg.bookingNo">
								</div>
							</div>
							<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">Gross Weight</label> 
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" name="netWeight" form-name="dgform"
										ng-model="dg.grossWeight" validation="number">
								</div>
							</div>
			
			
			<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">Reject Remarks</label> 
								<div class="col-md-5">
									<textarea type="text" class="form-control input-sm" name="reject_remarks" 
										ng-model="dg.reject_remarks" ></textarea>
								</div>
							</div>
							
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							  
						         <div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">Number and Type of Outer Packing</label> 
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" name="outerPacking" form-name="dgform"
										ng-model="dg.outerPacking">
								</div>
							</div>
							<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">Number and Type of Inner Packing</label> 
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" name="innerPacking" 
										ng-model="dg.innerPacking" >
								</div>
							</div>
							<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">Is Outer Packing U.N Test Marked</label> 
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" name="testMarked" form-name="dgform"
										ng-model="dg.testMarked" >
								</div>
							</div>	 
											<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">UN Number</label> 
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" name="unNo" form-name="dgform"
										ng-model="dg.unNo" >
								</div>
							</div>	
							
									<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">Proper Shipping Name</label> 
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" name="loLukoilNavigo6soRcvd" form-name="dgform"
										ng-model="dg.shippingName" >
								</div>
							</div>	
							
							<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">Technical Name</label> 
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" name="loLukoilNavigo6soRcvd" form-name="dgform"
										ng-model="dg.technicalName" >
								</div>
							</div>	
							
									<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">IMO Class</label> 
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" name="dgClass" form-name="dgform"
										ng-model="dg.dgClass" >
								</div>
							</div>	
							
									<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">Packing Group</label> 
								<div class="col-md-5">
								<select class="form-control input-sm" name="packingGroup"   form-name="dgform"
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
									<input type="text" class="form-control input-sm" name="netWeight" form-name="dgform"
										ng-model="dg.netWeight" validation="number">
								</div>
							</div>
							
							<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">Remarks</label> 
								<div class="col-md-5">
									<textarea type="text" class="form-control input-sm" name="EmergencyContact" 
										ng-model="dg.remarks" ></textarea>
								</div>
							</div>
								
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
						
								<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">Flash Point</label> 
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" name="flashPoint" form-name="dgform"
										ng-model="dg.flashPoint">
								</div>
							</div>
								<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">Any Subsidiary Risk Label</label> 
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" name="subsidaryLevel" form-name="dgform"
										ng-model="dg.subsidaryLevel">
								</div>
							</div>
										<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">EMS and MFAG number</label> 
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" name="emsMfagNo"
										ng-model="dg.emsMfagNo" >
								</div>
							</div>
						
							
						<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">Marine Pollutant</label> 
								<div class="col-md-5">
								<select class="form-control input-sm" name="marinePollutant"   form-name="dgform"
								   ng-model="dg.marinePollutant" >
 						             <option value="Y">Yes</option>
						             <option value="N">No</option> 
 		   						</select> 
								</div>
							</div>
							<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">State</label> 
								<div class="col-md-5">
								<select class="form-control input-sm" name="solidLiquid"   form-name="dgform"
								   ng-model="dg.solidLiquid" >
 						             <option value="solid">Solid</option>
						             <option value="liquid">Liquid</option> 
						             <option value="gas">Gas</option> 
 		   						</select> 
								</div>
							</div>
							
							<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">Capacity of Drums in Litres(If Applicable)</label> 
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" name="drumCapacity" ng-pattern-restrict="^[0-9.-]*$"
										ng-model="dg.drumCapacity">
								</div>
							</div>
							
							<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">Emergency Contact</label> 
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" name="EmergencyContact" 
										ng-model="dg.emergencyContact" >
								</div>
							</div>
							
							<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">Limited Quantity</label> 
								<div class="col-md-5">
								<select class="form-control input-sm" name="EmergencyContact"   form-name="dgform"
								   ng-model="dg.limitedQty" >
 						             <option value="Y">Yes</option>
						             <option value="N">No</option> 
 		   						</select>
									 
								</div>
							</div>
							
							<div class="form-group" >
								<label class="control-label col-md-6 col-lg-6">Excepted Quantity</label> 
								<div class="col-md-5">
								<select class="form-control input-sm" name="EmergencyContact"   form-name="dgform"
								   ng-model="dg.exceptedQty" >
 						             <option value="Y">Yes</option>
						             <option value="N">No</option> 
 		   						</select> 
								</div>
							</div>
							 
							
							<security:authorize access="hasRole('${form_code}_${upload}')">
					<div class="form-group" >							
							<label class="control-label col-md-3 col-lg-3">Attachment files:</label>
								<div class="col-md-8">
								<div class="input-group">
								 <input type="file" class="form-control btn-primary" name="excelfile"
								  onchange="angular.element(this).scope().uploadFile(this)" />
								  
								    	<span class="input-group-btn ">
										<button class="btn btn-info input-sm" type="button"
											ng-click="adduploadfiles()" data-toggle="tooltip" title="Add File">
											<i class="fa fa-plus"></i>
										</button>
									</span>  
									</div>
								</div>
								<div class="col-sm-12 col-md-8 col-lg-8">
						<div class="" ng-repeat="(tIndex, filelist) in dg.files">
								<a id="tbnewExport{{tIndex}}" style="display: none"
											href="{{filelist.filepath}}"
											download="{{filelist.filename}}"></a> 
											{{tIndex+1}} ) <a ng-click="downloadNewFile(tIndex)" style="color:green">{{filelist.filename}}</a>
											<button class="btn btn-default input-sm" type="button"
											ng-click="deleteuploadfiles(filelist.filename)" data-toggle="tooltip" title="Delete file">
											<i class="fa fa-trash"></i>
										</button>
											 
											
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
						 
							<button ng-model="add" class=" btn btn-success"
 								data-ng-click="save(dg,dgform,'A')"
								type="submit">
							<i class="fa fa-save"></i> Approve
							</button>
 							<button  class="btn btn-primary"
								data-ng-click="reject(dg,dgform,'C')"
								type="submit">
							<i class="fa fa-save"></i> Reject
							</button>
							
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