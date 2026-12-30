<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
			<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">
	       <form class="form-horizontal" name="cashBankForm">
		        <div class="row">
		    	   <div class="col-sm-12 col-md-12 col-lg-12">
			        	 <div class="col-sm-6 col-md-6 col-lg-6">
							<fieldset>
								<div class="form-group">
						          <label for="inputPassword" class="control-label col-md-5">From Date
						          <span style="color: red;">*</span></label>
						          	<div class="input-group input-append date" id="tdr_fromDate">
						          		<input type="text" class="form-control input-sm" placeholder="dd/mm/yyyy"
						          									ng-model="sailingVsBean.fromDate" name="fromDate" id="fromDate">
									 	<span class="input-group-addon add-on">
						     				<span class="glyphicon glyphicon-calendar"></span>
										</span>
						  			  </div>
						        </div>
							</fieldset>
						</div>
						<div class="col-sm-6 col-md-6 col-lg-6">
							<fieldset>
								<div class="form-group">
						          <label for="inputPassword" class="control-label col-md-5">To Date
						          <span style="color: red;">*</span></label>
						          <div class="col-md-7">
						               <div class="input-group input-append date" id="tdr_toDate">
						          		<input type="text" class="form-control input-sm" placeholder="dd/mm/yyyy"
						          									ng-model="sailingVsBean.toDate" name="toDate" id="toDate">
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
		           	<button class="btn btn-primary" ng-click="exportSailTDR(sailingVsBean)">
		            	<i class="fa fa-search"></i>Export Excel
		           	</button>
		           	<a id="excelExportSailTDR" style="display:none" ng-href={{sailingBean.filePath}} download={{sailingBean.fileName}}></a>				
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
         	<th class="sorting" st-sort="voyage">Voyage ID</th>
       		<th class="sorting" st-sort="sailingDate">Sailing Date</th>
        	<th class="sorting" st-sort="pol">POL</th>
       		<th class="sorting" st-sort="polSeq">POL Sequence</th>
       		<th class="sorting" st-sort="noOfLoadings">No of Loadings</th>
       		<th class="sorting" st-sort="firstApprDate">First TDR Approval Date</th>
       		<th class="sorting" st-sort="lastApprDate">Last TDR Approval Date</th>
       		<th class="sorting" st-sort="caFirstApprDate">CA First Approval Date</th>
       		<th class="sorting" st-sort="caLastApprDate">CA Last Approval Date</th>
      </tr>
     </thead>
     <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objItem in displayedCollection">
        <td> {{objItem.voyage}} </td>
        <td> {{objItem.sailingDate}} </td>
        <td>{{objItem.pol}}</td>
       <td>{{objItem.polSeq}}</td>
       <td>{{objItem.noOfLoadings}}</td>
       <td>{{objItem.firstApprDate}}</td>
       <td>{{objItem.lastApprDate}}</td>     
       <td>{{objItem.caFirstApprDate}}</td>    
       <td>{{objItem.caLastApprDate}}</td>         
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
   

