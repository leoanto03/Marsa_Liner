<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
   <%@include file="/views/layout/panel-header.jsp"%>
    <input type="hidden" value="${form_code}" id="form_code_id" />
  <div class="panel panel-default">
  
  <div class="form-body form-horizontal">
				
				<div class="row m-t-sm">

					<div class="col-sm-12 col-md-3 col-lg-3 ">

						<div class="form-group">
							<fieldset>
								<div class="form-group">
									<label class="col-md-5 control-label  vessel-text">From
										Date</label>
									<div class="col-md-7">

										<ng-bs3-datepicker data-ng-model="exportExcelBean.frmDate"
											id="fromDate" />
									</div>
								</div>

							</fieldset>
						</div>
					</div>
					<div class="col-sm-12 col-md-3 col-lg-3 ">
						<div class="form-group">
							<fieldset>
								<div class="form-group">
									<label class="col-md-5 control-label  vessel-text">To
										Date</label>
									<div class="col-md-7">

										<ng-bs3-datepicker data-ng-model="exportExcelBean.toDate" id ="toDate"/>
									</div>
								</div>

							</fieldset>
						</div>

					</div>
					
					<div class="col-sm-12 col-md-4 col-lg-4">
					<fieldset>
					 <div class="form-group">
        <label class="col-md-5 control-label">Find Contra code</label>
							<div class="col-md-6">
     <div id="cncode" class="selectivity-input example-input selectivity-slot cncode" >
     <input type="text" class="input-sm selectivity-single-select-input" nextvalue="cncode"></div>  
  
    
      
         
        </div>
       </div>
					
						</fieldset>
						
				</div>


					<div align="center">
						<div class="col-md-12 ">
												
								<button class="btn btn-primary" ng-click="search()">
										<i class="fa fa-search"></i>Search
									</button>
							
																	
								<button class="btn btn-primary" ng-click="excel()">
										<i class="fa fa-search"></i>Export Excel
									</button>
									
									<button class="btn btn-primary" ng-click="viewall()">
										<i class="fa fa-search"></i>View All Records
									</button>
									</div>
							
						</div>
						<div class="col-md-12" style="font-size: 14px;padding: 0;color:red;">
      <span> &nbsp;&nbsp;&nbsp; * By Default List displays only <b>2023 Year records</b>.To view All records click <b>"View All Records"</b> button</span><br>
     </div>



					</div>


				</div>


			
		</div>
   <div class="table-responsive ">
    <table class="table table-striped table-hover dataTable no-footer">
     <thead class="dataTables-Main-Head">
      <tr>
       <th class="width_1">
       </th>
       <th class="sorting" st-sort="contraNo">Contra No.</th>
       <th class="sorting" st-sort="contraDate">Contra Date</th>
       <th class="sorting" st-sort="supplier">Payer</th>
       <th class="sorting" st-sort="company">Company</th> 
       <!-- <th class="sorting" st-sort="amount">Dispute Amount</th> -->
       <th class="sorting" st-sort="user">User</th>
       <th class="text-center">Action</th>
      </tr>
     </thead>
     <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objContraBean in displayedCollection">
       <td class="">
        <label class="i-checks m-b-none">
         <input type="checkbox" name="post[]">
         <i></i>
        </label>
        <td>
        <a ng-click="view(objContraBean.contraNo)">
			 <span tooltip="{{objContraBean.contraNo}}" class="tool-tip-span">{{objContraBean.contraNo}}</span>
	         </a>
       </td>
       <td class="sorting ">{{objContraBean.contraDate}}</td>
       <td class="sorting ">{{objContraBean.payerName}}</td>
        <td class="sorting ">{{objContraBean.company}}</td>
        <!-- <td class="sorting ">{{objContraBean.amount}}</td> -->
        <td class="sorting ">{{objContraBean.createdBy}}</td>
       <td class=" td-actions text-center">
        <security:authorize access="hasRole('${form_code}_${modify}')">
         <span ng-if="objContraBean.urIsEdit=='true'">
          <i class="fa  fa-pencil text-success text" data-ng-click="editRow(objContraBean.contraNo,$index)"></i>
         </span>
        </security:authorize>
        <security:authorize access="hasRole('${form_code}_${delete}')">
         <span ng-if="objContraBean.urIsDelete=='true'">
          <i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteRow(objContraBean.contraNo,$index)"></i>
         </span>
        </security:authorize>
       </td>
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
