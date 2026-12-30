<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
    <%@include file="/views/layout/allo_panel-header.jsp"%>
  <!-- <div class="panel-heading panel-heading-list padding-right-0 padding-left-0 float-left font-bold"> -->   
<!--    <input type="text" st-search="" class="form-control " placeholder="Search" > -->
  <!-- </div> -->
  <div class="panel-body float-left padding-0">
              <div class="form-group ">
        <label style="
    margin-left: 13px;" ng-if ="translo.voyage !=null"><b>Voyage:   </b> </label>     
	   <label style="
    margin-left: 10px;" ng-if ="translo.voyage !=null" ><b>{{translo.voyage}}</b></label>
       </div>
            <div class="table-responsive "  ng-if ="translo.voyage !=null">
         <table  
          class="table table-striped table-hover dataTable no-footer" >
          <thead class="dataTables-Main-Head" >
           <tr>
            <th class="width_5 sorting">S.no</th>
           <!--  <th class="width_10 sorting " ng-if ="translo.voyage ==null" >Voyage</th> -->   
            <th class="width_20 sorting"  st-sort="journal_no">Journal No</th>
             <th class="width_20 sorting"  st-sort="journal_narration">Journal Narration</th>
            <th class="width_20 sorting"  st-sort="journal_credit">Credit</th>
            <th class="width_20 sorting"  st-sort="journal_debit">Debit</th>
            <th class="width_20 sorting"  st-sort="balance">Balance</th>
           </tr>
          </thead>
         <tbody class="dataTables-Main-Body">
           <tr data-ng-class="$index % 2 == 0? 'even' : 'odd' " ng-repeat="objPortMasterItem in displayedCollection">
            <td class="width_5">{{$index+1}}</td>
           <!--  <td class="width_10 sorting " st-sort = "">{{objPortMasterItem.journal_voyage}}</td> -->
             <td class="width_20 sorting " >{{objPortMasterItem.journal_no}}</td>
                         <td class="width_20 sorting " >{{objPortMasterItem.journal_narration}}</td>
               <td class="width_20 sorting ">{{objPortMasterItem.journal_credit}}</td>
            <td class="width_20 sorting " >{{objPortMasterItem.journal_debit}}</td>
            <td class="width_20 sorting ">{{objPortMasterItem.balance}}</td> 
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
       
           <div class="table-responsive "  ng-if ="translo.voyage ==null" >
         <br>
         <table  
          class="table table-striped table-hover dataTable no-footer" >
          <thead class="dataTables-Main-Head" >
           <tr>
            <th class="width_5 sorting">S.no</th>
            <th class="width_15 sorting " >Voyage</th>  
            <th class="width_15 sorting">Credit</th>
            <th class="width_15 sorting">Debit</th>
            <th class="width_15 sorting">Balance</th>
           </tr>
          </thead>
         <tbody class="dataTables-Main-Body">
           <tr data-ng-class="$index % 2 == 0? 'even' : 'odd' " ng-repeat="objPortMasterItem in displayedCollection">
            <td class="width_5">{{$index+1}}</td>
           <td><a ng-click="view(objPortMasterItem.journal_voyage)">
		             <span tooltip="{{objPortMasterItem.journal_voyage}}"
		              class="tool-tip-span font-blue">{{objPortMasterItem.journal_voyage}}</span>
		         </a>
       </td>
            <td class="width_15 sorting " st-sort = "">{{objPortMasterItem.journal_credit}}</td>
            <td class="width_15 sorting " st-sort = "">{{objPortMasterItem.journal_debit}}</td>
            <td class="width_15 sorting " st-sort = "">{{objPortMasterItem.balance}}</td> 
           </tr>	
           <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" >
            <td class="width_5"></td>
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
   <footer class="panel-footer">
    <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
   </footer>
  </div>
  </div>
  </div>
  
  
