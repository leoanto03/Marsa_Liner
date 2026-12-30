<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form ">
  <%@include file="/views/layout/panel-header-form.jsp"%>
  <input type="hidden" value="${form_code}" id="form_code_id">
  <div class="panel-body " st-table="displayedCollection" st-safe-src="rowCollection">
   <div class="table-responsive ">
      <div class="panel panel-default panel-default-list" st-table="displayedCollection" >
       <div class="panel-body float-left padding-0" style="width: 100%; height: 400px; overflow-y: scroll ;overflow-x: scroll">
              <div class="form-group ">
        <label style="
    margin-left: 13px;"><b>Voyage:    </b> </label>     
	   <label style="
    margin-left: 10px;"  ><b>{{translo.voyage}}</b></label>
       </div>
          <div class="table-responsive" >
         <br>
         <table  
          class="table table-striped table-hover dataTable no-footer" >
          <thead class="dataTables-Main-Head" >
           <tr>
            <th class="width_5 sorting">S.no</th>
            <th class="width_15 sorting ">Journal No</th>  
              <th class="width_15 sorting ">Journal Narration</th>  
            <th class="width_15 sorting">Credit</th>
            <th class="width_15 sorting">Debit</th>
            <th class="width_15 sorting">Balance</th>
           </tr>
          </thead>
         <tbody class="dataTables-Main-Body">
           <tr data-ng-class="$index % 2 == 0? 'even' : 'odd' " ng-repeat="objPortMasterItem in displayedCollection">
            <td class="width_5">{{$index+1}}</td>
          <td class="width_15 sorting " st-sort = "" >{{objPortMasterItem.journal_no}}</td>  
           <td class="width_15 sorting " st-sort = "" >{{objPortMasterItem.journal_narration}}</td>  
            <td class="width_15 sorting " st-sort = "">{{objPortMasterItem.journal_credit}}</td>
            <td class="width_15 sorting " st-sort = "">{{objPortMasterItem.journal_debit}}</td>
            <td class="width_15 sorting " st-sort = "">{{objPortMasterItem.balance}}</td> 
           </tr>	
           <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" >
            <td class="width_5"></td>
               <td class="width_15"></td>
            <td class="width_10 sorting font-bold">Total</td>
               <td class="width_10 sorting font-bold">{{IsumOfCredit | number:2}}</td>
            <td class="width_10 sorting font-bold">{{IsumOfDebit | number:2}}</td>
            <td class="width_20 sorting font-bold">{{IsumOfTotal | number:2}}</td>
           </tr>
          </tbody> 
         </table>
        </div>
        	<%-- 	<footer class="panel-footer panel-footer-list">
				<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
			</footer> --%>
       </div>
      </div>
   </div>
   <footer class="panel-footer">
    <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
   </footer>
  </div>
  </div>
  </div>
  
