
<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
 
	<div class="panel panel-default panel-default-form "> 
	<div class="panel-heading panel-heading-form font-bold">
   <ol class="breadcrumb in line-block padding-left-10">
    <li>
     <a>MIS</a>
    </li>
    <li>
   <a>Reports</a>
    </li>
    <li>
     <a>KYC Details</a>
    </li>
   </ol>
  </div>
		<div class="panel-body">
			<form name="stackusageForm" class="form-horizontal" novalidate>
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group ">
								<label class="col-md-5 control-label">Customer</label>
								<div class="col-md-7">
									<div class="input-group">
										<selectivity list="mloList" property="kyc.customer"
											id="mlo_id" ng-model="kyc.customer" name="mlo_id"
											validation="required" friendly-name="CUSTOMER"
											form-name="stackusageForm"  ></selectivity>
										<span class="input-group-btn ">
											<button class="btn btn-info input-sm" type="button"
												ng-click="clearData('MLO')" style="margin-top: -4px">
												<i class="fa fa-times"></i>
											</button>
										</span>
									</div>



								</div>
							</div>

						</fieldset>
					</div>
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">From Dt </label>
								<div class="col-md-7 inputGroupContainer">
									<div class="input-group input-append date" id="validFromDate">
										<input type="text" class="form-control input-sm"
											name="validFrom" id="validFrom"
											ng-model="kyc.validfrom" placeholder='dd/mm/yyyy' /> <span
											class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>
								</div>
							</div>

						</fieldset>
					</div>
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
						
							<div class="form-group">
								<label class="col-md-5 control-label">To Dt</label>
								<div class="col-md-6 inputGroupContainer">
									<div class="input-group input-append date" id="validToDate">
										<input type="text" class="form-control input-sm"
											name="validTo" id="validTo" ng-model="kyc.validto"
											placeholder='dd/mm/yyyy' /> <span
											class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>
								</div>
							</div>
					

						</fieldset>
					</div>


				</div>

				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<div class="content">
							<div class="form-actions">
								<div class="row">
									<div class="col-md-12">
										<button class="btn btn-success" type="button" 
											ng-click="submit()">
											<i class="fa fa-search"></i> Search
										</button>		
										<button class="btn btn-info" type="button" 
											ng-click="excelexport()"    id="generateinvoice">
											<i class="fa fa-file-excel-o"></i> EXCEL EXPORT
										</button>
								 		
									<button class="btn btn-basic" type="reset"
											ng-click="resetData()">
											<i class="fa fa-refresh"></i> Reset
										</button>
											<div class="excel"></div>				 
									</div>
								</div>
							</div>
						</div>
					</div>
				</div>
				</div>
				
				
				<div class="wrapper-md">
				 
				
	 
   
  <div class="panel-body float-left padding-0" st-table="displayedCollectionFollowup" st-safe-src="rowCollection" style="width:100%">
   <%@include file="/views/layout/panel-header.jsp"%>
   <div class="table-responsive ">
     <table id="dt_basic1" class="table table-striped table-bordered table-hover dataTable no-footer" width="100%" role="grid" aria-describedby="dt_basic1_info">
 
      <thead class="dataTables-Main-Head">
      <tr>
      
      <th class="width_5 text-center" st-sort="customId">Cust Code</th>
         <th class="width_5 text-center" st-sort="custname">Cust Name</th>
                 <th class="width_5 text-center" st-sort="meetCallDate">Meeting/Call Date</th>
                 <th class="width_5 text-center" st-sort="referral">Referral Source</th>
                 <th class="width_5 text-center" st-sort="nextFollowUpDate">Next FollowUp Date</th>
                 <th class="width_10 text-center" st-sort="customCommunicate">Communication</th>
                 <th class="width_20 text-center" st-sort="customBound">Direction</th>
                 <th class="width_20 text-center" st-sort="subject">Subject</th>
                 <th class="width_20 text-center" st-sort="message">Message</th>
                 <th class="width_15 text-center" st-sort="assignedName">Assigned To</th>
                  <th class="width_15 text-center" st-sort="personmet">Person Met</th>
                  
                </tr>
      </thead>
	  
	  <tbody class="dataTables-Main-Body">
     
	    <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="customComm in displayedCollectionFollowup track by $index">
	         <td class="width_20  text-center">{{customComm.customId}}</td>
	     <td class="width_20  text-center">{{customComm.custname}}</td>
                 <td class="width_20  text-center">{{customComm.meetCallDate}}</td>
                 <td class="width_20  text-center">{{customComm.referral}}</td>
                 <td class="width_20  text-center">{{customComm.nextFollowUpDate}}</td>
                 <td class="width_1 text-center">
                {{customComm.customCommunicate}}
                 </td>
                 <td class="width_20 text-center">
             {{customComm.customBound}}
                 </td>
                 <td class="width_20 text-center">{{customComm.subject}}</td>
                 <td class="width_20 text-center">{{customComm.message}}</td>
                 <td class="width_20 text-center">{{customComm.assignedName}}</td>
                  <td class="width_20 text-center">{{customComm.personmet}}</td>
           
                </tr>
        
      </tbody>
     </table>
    </div> 
    <footer class="panel-footer">
     <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
    </footer>
   </div>
  </div>
		
			
			
		</div>
	</div>

</div> 