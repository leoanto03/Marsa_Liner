<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
			<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">
	       <form class="form-horizontal" name="storageInvoiceReportForm">
	       		<script>
			function sortTable(n) {
				  var table, rows, switching, i, x, y, shouldSwitch, dir, switchcount = 0;
				  table = document.getElementById("myTable");
				  switching = true;
				  //Set the sorting direction to ascending:
				  dir = "asc"; 
				  /*Make a loop that will continue until
				  no switching has been done:*/
				  while (switching) {
				    //start by saying: no switching is done:
				    switching = false;
				    rows = table.rows;
				    /*Loop through all table rows (except the
				    first, which contains table headers):*/
				    for (i = 1; i < (rows.length - 1); i++) {
				      //start by saying there should be no switching:
				      shouldSwitch = false;
				      /*Get the two elements you want to compare,
				      one from current row and one from the next:*/
				      x = rows[i].getElementsByTagName("TD")[n];
				      y = rows[i + 1].getElementsByTagName("TD")[n];
				      /*check if the two rows should switch place,
				      based on the direction, asc or desc:*/
				      if (dir == "asc") {
				        if (x.innerHTML.toLowerCase() > y.innerHTML.toLowerCase()) {
				          //if so, mark as a switch and break the loop:
				          shouldSwitch= true;
				          break;
				        }
				      } else if (dir == "desc") {
				        if (x.innerHTML.toLowerCase() < y.innerHTML.toLowerCase()) {
				          //if so, mark as a switch and break the loop:
				          shouldSwitch = true;
				          break;
				        }
				      }
				    }
				    if (shouldSwitch) {
				      /*If a switch has been marked, make the switch
				      and mark that a switch has been done:*/
				      rows[i].parentNode.insertBefore(rows[i + 1], rows[i]);
				      switching = true;
				      //Each time a switch is done, increase this count by 1:
				      switchcount ++;      
				    } else {
				      /*If no switching has been done AND the direction is "asc",
				      set the direction to "desc" and run the while loop again.*/
				      if (switchcount == 0 && dir == "asc") {
				        dir = "desc";
				        switching = true;
				      }
				    }
				  }
				}
			</script>
		        <div class="row">
		    	   <div class="col-sm-12 col-md-12 col-lg-12">
			        	 <!-- <div class="col-sm-6 col-md-6 col-lg-6">
							<fieldset>
								<div class="form-group">
       <label class="col-md-4 control-label">Invoice Type<span style="color: red;">*</span></label>
           <selectivity list="salesTypeList" ng-model="invoiceDraft.invoiceType" property="invoiceDraft.invoiceType" name="invoiceType"
         friendly-name="Invoice Type"></selectivity> 
         </div>
       <div class="form-group">
       <label class="col-md-4 control-label"> Company
			           <span style="color: red;">*</span>
			          </label>
       <div class="col-md-8">
			           <selectivity list="companyList" ng-model="storageInvoiceReportBean.company" property="storageInvoiceReportBean.company"
			           id="company_id" object="company" name="company_id"
			           validation="required" friendly-name="Company" form-name = "storageInvoiceReportForm"></selectivity>
			          </div>
			          </div>
      </div>
							</fieldset>
						</div> -->
							<div class="col-sm-4 col-md-4 col-lg-4">
							<fieldset>
							<div class="form-group">
      <label class="control-label col-md-5"> Sort By
			           <span style="color: red;">*</span>
			          </label>
			          <div class="col-md-7" >
           <selectivity list="salesTypeList" ng-model="collectionforcast.sortby" property="collectionforecast.sortBy"
			           id="sortBy" object="sortBy" name="sortBy"
			           validation="required" friendly-name="Sort By" form-name = "storageInvoiceReportForm"></selectivity>
			              </div>
         </div>
						<!-- 	<div class="form-group">
       <label class="control-label col-md-5">Customer<span style="color: red;">*</span></label>
       <div class="col-md-7" >
           <selectivity list="salesTypeList" ng-model="companydatewiseReportBean.invoiceType" property="companydatewiseReportBean.invoiceType" name="invoiceType"
         friendly-name="Invoice Type"></selectivity> 
         </div>
         </div> -->
								
							</fieldset>
						</div>
						
						<div class="col-sm-4 col-md-4 col-lg-4">
							<fieldset>
							
		  <div class="form-group">
        <label class="col-md-4 control-label">CUSTOMER</label>
        <div class="col-md-8">
        
       <select id="customer" multiple="multiple"  name="customer" ng-model="collectionforecast.lcustomer"
      ng-options="option.text for option in customerList" data-dropdownmultiselect>    
        <option data-ng-repeat="option in customerList" value="{{getcustomer(option)}}" data-ng-bind-template="{{option.text}}"></option>
     </select>  
        </div>
       </div>
						        </fieldset>
						        </div>
						<div class="col-sm-4 col-md-4 col-lg-4">
							<fieldset>
							
							<div class="form-group">
						          <label for="inputPassword" class="control-label col-md-5">Date
						          <span style="color: red;">*</span></label>
						          <div class="col-md-7">
						          	<div class="input-group input-append date" id="tdr_fromDate">
						          		<input type="text" class="form-control input-sm" placeholder="dd/mm/yyyy"
						          									ng-model="collectionforecast.fromDate" name="fromDate" id="fromDate">
									 	<span class="input-group-addon add-on">
						     				<span class="glyphicon glyphicon-calendar"></span>
										</span>
						  			  </div>
						  			  </div>
						        </div>
						        </fieldset>
						        </div>
								<!-- <div class="form-group">
						          <label for="inputPassword" class="control-label col-md-5">To Date
						          <span style="color: red;">*</span></label>
						          <div class="col-md-7">
						               <div class="input-group input-append date" id="tdr_toDate">
						          		<input type="text" class="form-control input-sm" placeholder="dd/mm/yyyy"
						          									ng-model="companydatewiseReportBean.toDate" name="toDate" id="toDate">
									 	<span class="input-group-addon add-on">
						     				<span class="glyphicon glyphicon-calendar"></span>
										</span>
						  			  </div>
						          </div>
						        </div>
							</fieldset> -->
						</div>
					</div>				
	        	</div>
		        <div class="form-actions">
		         <div class="row">
		          <div class="col-md-12 ">
		           <!-- 	<button class="btn btn-success" ng-click="viewReport()">
		            	<i class="fa fa-search"></i>View
		           	</button> -->
		           	 	<button class="btn btn-success" ng-click="view(collectionforecast)">
		            	<i class="fa fa-search"></i>View
		           	</button>
		           	<button class="btn btn-primary" ng-click="exportExcel(collectionforecast)">
		            	<i class="fa fa-search"></i>Export Excel
		           	</button>
		           		<button class="btn btn-info" type="reset" class="btn btn-success"
							ng-click="formreset()">
							<i class="fa fa-undo"> </i>Reset
						</button>	
		           	<a id="excelExportCompdate" style="display:none" ng-href={{collectionforecast.filePath}} download={{collectionforecast.fileName}}></a>				
		           	<!--  <button class="btn btn-info" type="reset" class="btn btn-success">
		            <i class="fa fa-undo"></i>Reset
		           </button> -->
		          </div>
		         </div>
		        </div>
		        
		      <!--   <div class="panel-body float-left padding-0" style="width: 61%;margin-left: 20%;">
				   <div class="table-responsive ">
				<table class="table table-striped table-hover dataTable no-footer">
				
				
				<thead class="dataTables-Main-Head">
				<tr>
				<th style=" text-align:  center;">FORMULA USED</th>
				
				</tr>
				<tr><th style="font-size:12px; text-align: center;">Expected payment in days :   (week 1 remittance *  week 1 actual payment + week 2 remittance *  week 2 actual payment + ............  week 8 remittance *  week 8 actual payment)  /Last 8 weeks remittance	
								
								</th>
								</tr><tr>
								<th style="font-size:12px;text-align: center;">	
	Expected date to receive :  Expected payment in days + Invoice Date</th>

				</tr>
				<tr>
				<th style="font-size: 12px;text-align: center;">Amount For Customer :If Forecast date > Expected date then  Total Invoice Amount else 0.</th>
				</tr>
				</thead>
				</table>
				</div>
				</div> -->
		        
		       	<div class="panel-body float-left padding-0 "style="width:100%"  ng-if="view1" >
				  <div class="table-responsive ">
    <table class="table table-striped table-hover dataTable no-footer" id="myTable" >
     <thead class="dataTables-Main-Head" >
    	 
							<tr>
								<th class="sorting" onclick="sortTable(0)">Date</th>
							    <th class="sorting" onclick="sortTable(1)" >Total(USD)</th>	
							    <th class="sorting"  onclick="sortTable(2)" ng-repeat="(trIndex, collection)  in nameList">{{collection}}</th>
							</tr>
						</thead >
						 <tbody class="dataTables-Main-Body" > 
      <tr data-ng-class="$index % 2 == 0 ? 'even' : 'odd'"  ng-repeat="(key, value) in collectionForeCastList[0] track by $index">
						<td >
						{{key}}
						</td>
					 <td>
						{{totalList[key]}}
						</td> 
						<td ng-repeat="(key1, value1) in collectionForeCastList track by $index">
						<a ng-click="getAmount($index,key)">{{value1[key]}}</a>
						</td> 
						</tr>
						</tbody>
						</table>
						</div>
						</div>	
		       <script type="text/ng-template" id="fileGenModal">
	<div class="modal-header" style="background-color:#F9F9F9;"> <b>INVOICE DETAILS</b> </div>
<div class="panel panel-default panel-default-list"
		st-table="displayedCollection" st-safe-src="rowCollection">
		 <table
					class="table table-striped b-t b-light table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head">
						<tr>
							<th class="sorting width_10" >customer Code </th>
							<th class="sorting width_15" >Customer Name  </th>
							<th class="sorting width_10">Excepted Date</th>
							<th class="sorting width_20" >Expected Days</th>
							<th class="sorting width_15" >Transaction No</th>
							<th class="sorting width_15" >Transaction Date</th>
							<th class="sorting width_25" >Transaction Amount</th>
							<th class="sorting width_25" >Age In Days</th>
<th class="sorting width_25" >Balance Amount</th>
						</tr>
</thead>
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							data-ng-repeat="popup in InvoiceList">
<td class="sorting width_15" >{{popup.customerCode}}</td>
<td class="sorting width_15" >{{popup.customerName}}</td>
<td class="sorting width_15" >{{popup.exceptedDate}}</td>
<td class="sorting width_15" >{{popup.expectedDays}}</td>
<td class="sorting width_15" >{{popup.transactionNo}}</td>
<td class="sorting width_15" >{{popup.transactionDate}}</td>
<td class="sorting width_15" >{{popup.transactionAmount}}</td>
<td class="sorting width_15" >{{popup.ageInDays}}</td>
<td class="sorting width_15" >{{popup.balanceAmount}}</td>
</tr>
</tbody>
</table>
</div>
		<div class="modal-footer" style="background-color:#F9F9F9;">
			<div style="margin-right:34%">
 			<button class="btn btn-success" ng-click="genCancel()"><i class="fa fa-tick"></i>OK</button></div>
		</div>
<style>
.ngdialog-content{
width: 1322px !important;
}
</style>
 </script>
	    	</form>
	    </div> <!-- /panel-body -->
	</div> <!-- /panel-default -->
   </div> <!-- /wrapper-md -->
   

