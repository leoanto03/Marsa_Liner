
<style>
.ngdialog-overlay {
	
}

.ngdialog {
	z-index: 1000;
}

.ngdialog.ngdialog-theme-plain .ngdialog-content {
	max-width: 100%;
	width: 85%;
	position: absolute;
	top: 20%;
	left: 7%;
	margin: 0 auto;
}
</style>
<div class="col-md-12 col-lg-12 col-sm-12"> 
					<h4 class="font-set chart-sima font-bold">Completed Voyage's</h4>					
					<div class="wrapper-md">
						<div class="panel panel-default panel-default-list"
							st-table="displayedCollectionrowRevCostCompleted" st-safe-src="rowRevCostCompleted">
							<div class="panel-body float-left padding-0" style="width: 100%;">
								<div class="table-responsive ">
									<table
										class="table table-striped table-hover dataTable no-footer">
										<thead class="dataTables-Main-Head">
											<tr>
											    <th class="width_20">S.No</th>
												<th class="width_20">Vessel</th>
												<th class="width_20">Voyage</th>
												<th class="width_20">Service</th>
												<th class="width_20 text-center">Closed date</th>
												<th class="width_20 text-center">Revenue</th>
												<th class="width_20 text-center">Cost</th>
												<th class="width_20 text-center">JV Share</th>
											</tr>
										</thead>
							 
										<tbody class="dataTables-Main-Body">
											<tr ng-repeat="voyageDetail in displayedCollectionrowRevCostCompleted">
											    <td class="width_20 text-center">{{$index+1}}</td>
												<td class="width_20 text-left">{{voyageDetail.vesselName}}</td>
												<td class="width_20 text-left">{{voyageDetail.voyageName}}</td>
												<td class="width_20 text-left">{{voyageDetail.sectorCode}}</td>												
												<td class="width_20 text-left">{{voyageDetail.closedDate}}</td>
												<td class="width_20 text-left">{{voyageDetail.revenue}}</td>
												<td class="width_20 text-left">{{voyageDetail.cost}}</td>
												<td class="width_20 text-left"><button type="button" class="btn btn-primary"
								ng-click="allocateRev(voyageDetail.voyageName,voyageDetail.jvType,voyageDetail.sectorCode)">Allocate Revenue</button></td>
											</tr>
										</tbody>
									</table>
								</div>
								<footer class="panel-footer panel-footer-list">
									<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
								</footer>
							</div>
						</div>
					</div>
				</div>
						  <div  class="LoadingIndicator" style="display:none;">
  <div id="loading-bar-spinner">
  <div class="cg-busy-default-sign">
  <div class="cg-busy-default-spinner">
  <div class="bar1"></div>
  <div class="bar2"></div>
  <div class="bar3"></div>
  <div class="bar4"></div>
  <div class="bar5"></div>
  <div class="bar6"></div>
  <div class="bar7"></div>
  <div class="bar8"></div>
  <div class="bar9"></div>
  <div class="bar10"></div>
  <div class="bar11"></div>
  <div class="bar12"></div>
  </div><div class="cg-busy-default-text ng-binding">Loading...</div></div></div>
  </div>
				
<script type="text/ng-template" id="jvrevenueallocation">  
<div>
 <div class="modal-header"   style="background-color: white">
                <button type="button" class="close" 
                   data-dismiss="modal" ng-click="closeDialog()">
                       <span aria-hidden="true">&times;</span>
                       <span class="sr-only">Close</span>
                </button>
                <h4 class="modal-title" id="myModalLabel">
                    
JV REVENUE ALLOCATION
                </h4>
            </div>
            
 


            <div class="modal-body"   style="background-color: white">
        
                <form class="form-horizontal" role="form">
                <div ng-repeat="list in data">
                  <div class="form-group">
                    <label  class="col-sm-2 control-label"
                              for="inputEmail3">JV DATE</label>
                    <div class="col-sm-4">
 

  <div class="input-group input-append date" id="datetimepicker1">
          <input type="text" class="form-control input-sm" name="dataOfIssue" id="dataOfIssue" ng-model="list.dataOfIssue" placeholder='dd/mm/yyyy' />
          <span class="input-group-addon add-on">
           <span class="glyphicon glyphicon-calendar"></span>
          </span>
         </div>
                  </div><br><br>
                   <table class="table table-striped table-bordered table-hover dataTable no-footer">
                   <tr>
                   <th>Account Head</th>
 					<th>Account Head Name</th>
                    <th>Debit</th>
                     <th>Credit</th>
                   </tr>
                    <tr ng-repeat="tables in list.tables"> 
                   <td>{{tables.accountCode}}</td>
 				<td ng-if ="tables.accountCode=='20010004'">JV PARTNER ACCOUNT</td>
				<td ng-if ="tables.accountCode=='40000017'">JV FREIGHT INCOME</td>
                   <td>{{tables.bcDebitAmount|checkfunction}}</td>
                    <td>{{tables.bcCreditAmount|checkfunction}}</td> 
 

                   </tr>
                   
                   </table>
                   </div>
                 </form>
          
            </div>
            
         
            <div class="modal-footer"   style="background-color: white">
                  <button class="btn btn-primary" ng-click="confirm()">JV POST</button>
             
            </div>
        </div>
    </div>


  </script>