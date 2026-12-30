<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
			<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">
	       <form class="form-horizontal" name="storageInvoiceReportForm">
		        <div class="row">
		    	   <div class="col-sm-12 col-md-12 col-lg-12">
		    	      
		    	   		
						<div class="col-sm-3 col-md-3 col-lg-3">
							<fieldset>
									<div class="form-group">
										<label class="col-md-5 control-label">POL ISO</label>
										<div class="col-md-6"> 
											<selectivity list="portISOList" property="portwiseschedules.polportISO"
												id="portISO" name="portISO" ng-model="portwiseschedules.polportISO"
												friendly-name="Vessel" form-name="vesselPerfForm"></selectivity>
										</div>
									</div>
							</fieldset>
						</div>
						
						   	 <div class="col-sm-3 col-md-3 col-lg-3">
							<fieldset>
		    	   	<div class="form-group">
										<label class="col-md-5 control-label"> POL</label>
										<div class="col-md-7">
											<selectivity list="polList" property="portwiseschedules.pol"
												id="pol" name="pol" ng-model="portwiseschedules.pol"></selectivity>
										</div>
									</div> 
									</fieldset>
						</div>
						
								<div class="col-sm-3 col-md-3 col-lg-3">
							<fieldset>
								<div class="form-group">
										<label class="col-md-5 control-label">POD ISO</label>
										<div class="col-md-6">
											<selectivity list="portISOList" property="portwiseschedules.podportISO"
												id="portISO" name="portISO" ng-model="portwiseschedules.podportISO"
												friendly-name="Vessel" form-name="vesselPerfForm"></selectivity>
										</div>
									</div>
							</fieldset>
						</div>
						     	 <div class="col-sm-3 col-md-3 col-lg-3">
							<fieldset>
		    	   
		    	   	<div class="form-group">
										<label class="col-md-5 control-label"> POD </label>
										<div class="col-md-7">
											<selectivity list="podList" property="portwiseschedules.pod"
												id="pod" name="pod" ng-model="portwiseschedules.pod"></selectivity>
										</div>
									</div> 
									</fieldset>
						</div>
						
						 <div class="col-sm-3 col-md-3 col-lg-3">
							<fieldset>
		    	   
		    	   	<div class="form-group">
										<label class="col-md-5 control-label"> Service </label>
										<div class="col-md-7">
											<selectivity list="serviceList" property="portwiseschedules.service"
												id="service" name="service" ng-model="portwiseschedules.service"></selectivity>
										</div>
									</div> 
									</fieldset>
						</div>
						
		    	         	 <div class="col-sm-3 col-md-3 col-lg-3">
							<fieldset>
							
						
									
								<div class="form-group">
						          <label for="inputPassword" class="control-label col-md-4">From Date
						          <span style="color: red;">*</span></label>
						           <div class="col-md-7">
						          	<div class="input-group input-append date" id="tdr_fromDate">
						          		<input type="text" class="form-control input-sm" placeholder="dd/mm/yyyy"
						          									ng-model="portwiseschedules.fromDate" name="fromDate" id="fromDate">
									 	<span class="input-group-addon add-on">
						     				<span class="glyphicon glyphicon-calendar"></span>
										</span>
						  			  </div>
						  			   </div>
						        </div>
							</fieldset>
						</div>
		    	         	 <div class="col-sm-3 col-md-3 col-lg-3">
							<fieldset>
								<div class="form-group">
						          <label for="inputPassword" class="control-label col-md-5">To Date
						          <span style="color: red;">*</span></label>
						          <div class="col-md-7">
						               <div class="input-group input-append date" id="tdr_toDate">
						          		<input type="text" class="form-control input-sm" placeholder="dd/mm/yyyy"
						          									ng-model="portwiseschedules.toDate" name="toDate" id="toDate">
									 	<span class="input-group-addon add-on">
						     				<span class="glyphicon glyphicon-calendar"></span>
										</span>
						  			  </div>
						          </div>
						        </div>
							</fieldset>
						</div>
				
						
				
					</div>				
	        	</div>
		        <div class="form-actions">
		         <div class="row">
		          <div class="col-md-12 ">
		           	<button class="btn btn-success" ng-click="viewReport()">
		            	<i class="fa fa-search"></i>View
		           	</button>
		           	<button class="btn btn-primary" ng-click="exportportwiseschedules(portwiseschedules)">
		            	<i class="fa fa-search"></i>Export Excel
		           	</button>
		           	<button class="btn btn-info" type="reset" class="btn btn-success"
							ng-click="formreset()">
							<i class="fa fa-undo"> </i>Reset
						</button>	
		           	<a id="excelExportportschedules" style="display:none" ng-href={{bean.filePath}} download={{bean.fileName}}></a>				
		           	<!--  <button class="btn btn-info" type="reset" class="btn btn-success">
		            <i class="fa fa-undo"></i>Reset
		           </button> -->
		          </div>
		         </div>
		        </div>
		       <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="searchList">
  <%@include file="/views/layout/panel-header.jsp"%>
	<div class="panel-body padding-0">
   <div class="table-responsive ">
    <table class="table table-striped table-hover dataTable no-footer">
     <thead class="dataTables-Main-Head">
      <tr>
                                            
         	                                <th class="width_7 text-left sorting" st-sort="Vessel">Vessel</th>
											<th class="width_7 text-left sorting" st-sort="Service">Service</th>
											<th class="width_7 text-left sorting" st-sort="Voyage">Voyage</th>
											<th class="width_7 text-left sorting" st-sort="Rotation">POL</th>
											<th class="width_7 text-left sorting" st-sort="Eta">POL ETA</th>
										    <th class="width_7 text-left sorting" st-sort="Etb">POD</th>
											<th class="width_7 text-left sorting" st-sort="Etb">POD ETA</th>
										<!-- 	<th class="width_7 text-center sorting" st-sort="Ets">ETS</th> -->
											<!-- <th class="width_7 text-center sorting" st-sort="Port">Port Sequence</th>
											<th class="width_7 text-center sorting" st-sort="Remarks">Remarks</th>
											<th class="width_7 text-center sorting" st-sort="Leg">Leg</th>
								            <th class="width_7 text-center sorting" st-sort="Activity">Activity Name</th> -->
      </tr>
     </thead>
     <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objItem in displayedCollection">
                                            
											<td class="width_7 text-left" >{{objItem.vesselCode}}</td>
											<td class="width_7 text-left" >{{objItem.serviceCode}}</td>
											<td class="width_7 text-left" >{{objItem.voyageId}}</td>
											<td class="width_7 text-left" >{{objItem.pol}}</td>
											<td class="width_7 text-left">{{objItem.pol_eta}}</td>
											<td class="width_7 text-left">{{objItem.pod}}</td>
											<td class="width_7 text-left" >{{objItem.pod_eta}}</td>
											<!-- <td class="width_7 text-center" >{{objItem.ets}}</td> -->
											<!-- <td class="width_7 text-center" >{{objItem.portSequence}}</td>
											<td class="width_7 text-center" >{{objItem.remarks}}</td>
											<td class="width_7 text-center" >{{objItem.leg}}</td>
											<td class="width_7 text-center" >{{objItem.activityname}}</td> -->
											    
      </tr>
      <tr x-ng-show="showEmptyLabel">
       <td colspan="6" class="text-center">No Records Found</td>
      </tr>
     </tbody>
    </table>
   </div>
   <footer class="panel-footer">
    <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
   </footer>
  </div>
</div>
	    	</form>
	    </div> <!-- /panel-body -->
	</div> <!-- /panel-default -->
   </div> <!-- /wrapper-md -->
   

