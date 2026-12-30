
<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		
		<div class="panel-body">
			<form name="salessupportForm" class="form-horizontal" novalidate>
				<div class="row">

					
					<div class="col-sm-12 col-md-3 col-lg-4">
						<fieldset>

							<div class="form-group">
								<label class="col-md-5 control-label">Created Date</label>
								<div class="col-md-7">
								
								 <label class="col-md-7 control-label"
									           disabled="true">{{salessupportAdd.createdDate}}</label>
									
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-5 control-label">Customer</label>
								<div class="col-md-7">
                                   
                                   <label class="col-md-7 control-label"
									           disabled="true">{{salessupportAdd.customer}}</label>
                                
								</div>
							</div>
							
							<div class="form-group" >
								<label class="col-md-5 control-label">Cap Code</label>
								<div class="col-md-7">
                                   <label class="col-md-7 control-label"
									           disabled="true">{{salessupportAdd.capCode}}</label>
								</div>
							</div>
							
							

							<div class="form-group">
								<label class="col-md-5 control-label">Contact Person</label>
								<div class="col-md-7">
									 <label class="col-md-7 control-label"
									           disabled="true">{{salessupportAdd.conctPerson}}</label>
									
								</div>
							</div>
							
							<div class="form-group">
								<label class="col-md-5 control-label">Contact E-Mail</label>
								<div class="col-md-7">
									 <label class="col-md-7 control-label"
									           disabled="true">{{salessupportAdd.conctMail}}</label>
									
								</div>
							</div>
							

						<div class="form-group">
						  <label class="col-md-5 control-label">Customer Type</label>
							<div class="col-md-7">
							 <label class="col-md-7 control-label"
									           disabled="true">{{salessupportAdd.custType}}</label>
							    
							</div>
						</div>
						
						<div class="form-group ">
								<label class="col-md-5 control-label ">Operation Type</label>
								<div class="col-md-7">
  										 <label class="col-md-7 control-label"
									           disabled="true">{{salessupportAdd.operType}}</label>
 								</div>
	<br>
	<br>
	
							</div>				
							
							
							
							
							
							<div class="form-group">
						<label class="col-md-5 control-label">Visit Required</label>
							<div class="col-md-7">
					               <label class="i-checks checkbox-inline"> <input
										type="checkbox" name="visitReqd" ng-model="salessupportAdd.visitReqd" ng-click="visitreq()" disabled="true"> <i></i> 
									</label> 
								</div>
							</div>
									
						<div class="form-group">
								<label class="col-md-5 control-label">Follow Up Date</label>
								<div class="col-md-7">

                             <label class="col-md-7 control-label"
									           disabled="true">{{salessupportAdd.followUpDate}}</label>
									
								</div>
							</div>			
									
									
									
						</fieldset>

					</div>
					
                    
                <div class="col-sm-12 col-md-3 col-lg-4">
				   <fieldset>

						<div class="form-group">
								<label class="col-md-5 control-label">Call Date</label>
								<div class="col-md-7">
                                    <label class="col-md-7 control-label"
									           disabled="true">{{salessupportAdd.callDate}}</label>
									
								</div>
							</div>
							
                           <div class="form-group">
								<label class="col-md-5 control-label">Existing / New</label>
								<div class="col-md-7">
									  <label class="col-md-7 control-label"
									           disabled="true">{{salessupportAdd.custExist}}</label>
								</div>
							</div>
                            
                            <div class="form-group" >
								<label class="col-md-5 control-label">Territory Code</label>
								<div class="col-md-7">
									 
									 <label class="col-md-7 control-label"
									           disabled="true">{{salessupportAdd.terrCode}}</label>
								</div>
							</div>
                            
                        <div class="form-group">
								<label class="col-md-5 control-label">Contact Phone</label>
								<div class="col-md-7">
								 <label class="col-md-7 control-label"
									           disabled="true">{{salessupportAdd.conctPhone}}</label>
									
								</div>
							</div>

                         <div class="form-group">
								<label class="col-md-5 control-label">Customer Area / Location</label>
								<div class="col-md-7">
								 <label class="col-md-7 control-label"
									           disabled="true">{{salessupportAdd.conctLoc}}</label>
								</div>
							</div>

							 <div class="form-group">
								<label class="col-md-5 control-label">Commodity</label>
								<div class="col-md-7">
								<label class="col-md-7 control-label"
									           disabled="true">{{salessupportAdd.commodity}}</label>
								
								</div>
							</div>
							
							 <div class="form-group">
								<label class="col-md-5 control-label">Operating Ports</label>
								<div class="col-md-7">
									<label class="col-md-7 control-label"
									           disabled="true">{{salessupportAdd.operPorts}}</label>
									
								</div>
							</div>
							
							
							<div class="form-group" ng-if="tentativeFlag">
								<label class="col-md-5 control-label">Tentative Visit Date</label>
								<div class="col-md-7">

                                   <label class="col-md-7 control-label"
									           disabled="true">{{salessupportAdd.tentVstDate}}</label>
									
								</div>
							</div>
							
							<div class="form-group">
								<label class="col-md-5 control-label">Remarks if any</label>
								<div class="col-md-7">
								 <label class="col-md-7 control-label"
									           disabled="true">{{salessupportAdd.remarks}}</label>
								
								</div>
							</div>
							
							
							<div class="form-group" >
									<div class="col-md-5" style="margin-left:21%">
									<div class="radio radio-inline" >
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0" ng_model="salessupportAdd.isPotential"
											 value="yes" name="isPotential" 
											checked="checked" disabled="true"> <i></i>Potential
										</label>
									</div>
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0" ng_model="salessupportAdd.isPotential"
											 value="no" name="isPotential"
											checked="checked" disabled="true"> <i></i> Non Potential
										</label>
									</div>
									</div>
								</div> 
                         
						</fieldset>

					</div>
                    

				</div>
				
					<br>


				<div class="table-responsive" style="border: 1px solid #CCC;" ng-if="isEdit">
<table class="table table-striped table-hover dataTable no-footer"style="width: 100%">
	<thead class="dataTables-Main-Head"style="background-color: #e2e2e2;">		
						<tr>
							 <th colspan="4" rowspan="1" class="text-center"><h3>Follow Up Details</h3></th>
						</tr>		
						<tr>
							 <th colspan="1" rowspan="1" class="text-center width_2">S.No.</th>
							 <th colspan="1" rowspan="1" class="text-center width_10">Visit By</th>
							 <th colspan="1" rowspan="1" class="text-center width_10">Visit Date</th>
							 <th colspan="1" rowspan="1" class="text-center width_10">Remarks</th>
						</tr>
					</thead>
					<tbody class="dataTables-Main-Body" style="text-align:center">
						<tr ng-repeat="(trIndex,row) in  salessupportAdd.followUpDtls" data-ng-click="" >							
				    		<td class="width_2"><label> 
								{{trIndex + 1}}
								</label>
							</td>
				    		
							<td class="text-center  width_10">
							
								<label> 
								{{row.visiterName}}
								</label>
								
								
							</td>
							
							<td class="text-center width_10">
								
								<label> 
								{{row.visitDate}}
								</label>
								
							</td>
							
							<td class="text-center width_10">
									<label> 
								{{row.remarks}}
								</label>
								
							</td>
		
						</tr>
					</tbody>
				</table>
				
				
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